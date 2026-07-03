package validador.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import validador.grupos.Padrao;
import validador.regras.RegraMaximo;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@ValidadoPor(RegraMaximo.class)
public @interface Maximo {

        int value();

        String mensagem() default "Valor acima do maximo";

        Class<?>[] grupos() default Padrao.class;
}