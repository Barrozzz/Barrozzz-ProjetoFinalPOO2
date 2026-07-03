package validador.regras;

import java.lang.annotation.Annotation;

import validador.core.ContextoValidacao;
import validador.model.ResultadoValidacao;

public interface RegraValidacao<A extends Annotation> {

        void validar(ContextoValidacao<A> contexto, ResultadoValidacao resultado);
}