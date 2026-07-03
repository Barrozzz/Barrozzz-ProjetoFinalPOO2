package validador.regras;

import validador.annotations.Minimo;
import validador.core.ContextoValidacao;
import validador.model.ResultadoValidacao;

public class RegraMinimo implements RegraValidacao<Minimo> {

    @Override
    public void validar(ContextoValidacao<Minimo> contexto, ResultadoValidacao resultado) {
        Object valor = contexto.getValor();

        if (valor instanceof Number numero && numero.doubleValue() < contexto.getAnnotation().value()) {
            resultado.adicionarErro(contexto.getCampo().getName(), valor, contexto.getAnnotation().mensagem());
        }
    }
}