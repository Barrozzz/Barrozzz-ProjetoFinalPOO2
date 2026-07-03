package validador.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import validador.grupos.Padrao;
import validador.regras.RegraEmail;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@ValidadoPor(RegraEmail.class)
public @interface Email {

        String mensagem() default "Email invalido";

        Class<?>[] grupos() default Padrao.class;
}