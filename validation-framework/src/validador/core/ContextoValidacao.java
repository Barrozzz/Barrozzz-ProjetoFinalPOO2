package validador.core;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public class ContextoValidacao<A extends Annotation> {

    private final Field campo;
    private final Object valor;
    private final A annotation;
    private final Class<?> grupo;

        public ContextoValidacao(Field campo, Object valor, A annotation, Class<?> grupo) {
        this.campo = campo;
        this.valor = valor;
        this.annotation = annotation;
        this.grupo = grupo;
    }

        public Field getCampo() {
        return campo;
    }

        public Object getValor() {
        return valor;
    }

        public A getAnnotation() {
        return annotation;
    }

        public Class<?> getGrupo() {
        return grupo;
    }
}