package validador.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import validador.grupos.Padrao;
import validador.regras.RegraMinimo;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@ValidadoPor(RegraMinimo.class)
public @interface Minimo {

        int value();

        String mensagem() default "Valor abaixo do minimo";

        Class<?>[] grupos() default Padrao.class;
}