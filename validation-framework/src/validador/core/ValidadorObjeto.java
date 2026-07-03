package validador.core;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Arrays;

import validador.annotations.ValidadoPor;
import validador.factory.FactoryRegras;
import validador.factory.FactoryRegrasReflection;
import validador.grupos.Padrao;
import validador.model.ResultadoValidacao;
import validador.regras.RegraValidacao;

public class ValidadorObjeto {

    private final FactoryRegras regrasFactory;

        public ValidadorObjeto() {
        this(new FactoryRegrasReflection());
    }

        public ValidadorObjeto(FactoryRegras regrasFactory) {
        this.regrasFactory = regrasFactory;
    }

        public ResultadoValidacao validar(Object objeto) {
        return validar(objeto, Padrao.class);
    }

        public ResultadoValidacao validar(Object objeto, Class<?> grupo) {
        ResultadoValidacao resultado = new ResultadoValidacao();

        if (objeto == null) {
            resultado.adicionarErro("objeto", null, "Objeto nao pode ser nulo");
            return resultado;
        }

        for (Field campo : objeto.getClass().getDeclaredFields()) {
            campo.setAccessible(true);
            validarCampo(objeto, campo, grupo, resultado);
        }

        return resultado;
    }

    private void validarCampo(Object objeto, Field campo, Class<?> grupo, ResultadoValidacao resultado) {
        try {
            Object valor = campo.get(objeto);

            for (Annotation annotation : campo.getAnnotations()) {
                ValidadoPor validadoPor = annotation.annotationType().getAnnotation(ValidadoPor.class);

                if (validadoPor != null && regraPertenceAoGrupo(annotation, grupo)) {
                    executarRegra(campo, valor, annotation, grupo, validadoPor, resultado);
                }
            }
        } catch (IllegalAccessException e) {
            resultado.adicionarErro(campo.getName(), null, "Nao foi possivel acessar o campo");
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private void executarRegra(Field campo, Object valor, Annotation annotation, Class<?> grupo,
                               ValidadoPor validadoPor, ResultadoValidacao resultado) {
        RegraValidacao regra = regrasFactory.criar(validadoPor.value());
        ContextoValidacao contexto = new ContextoValidacao(campo, valor, annotation, grupo);
        regra.validar(contexto, resultado);
    }

    private boolean regraPertenceAoGrupo(Annotation annotation, Class<?> grupo) {
        try {
            Class<?>[] grupos = (Class<?>[]) annotation.annotationType().getMethod("grupos").invoke(annotation);
            return Arrays.asList(grupos).contains(grupo) || Arrays.asList(grupos).contains(Padrao.class);
        } catch (ReflectiveOperationException e) {
            return grupo == Padrao.class;
        }
    }
}