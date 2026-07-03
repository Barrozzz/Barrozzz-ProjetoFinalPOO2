package validador.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import validador.grupos.Padrao;
import validador.regras.RegraObrigatorio;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@ValidadoPor(RegraObrigatorio.class)
public @interface Obrigatorio {

        String mensagem() default "Campo obrigatorio";

        Class<?>[] grupos() default Padrao.class;
}