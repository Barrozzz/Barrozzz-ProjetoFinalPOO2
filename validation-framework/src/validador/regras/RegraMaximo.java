package validador.regras;

import validador.annotations.Maximo;
import validador.core.ContextoValidacao;
import validador.model.ResultadoValidacao;

public class RegraMaximo implements RegraValidacao<Maximo> {

    @Override
    public void validar(ContextoValidacao<Maximo> contexto, ResultadoValidacao resultado) {
        Object valor = contexto.getValor();

        if (valor instanceof Number numero && numero.doubleValue() > contexto.getAnnotation().value()) {
            resultado.adicionarErro(contexto.getCampo().getName(), valor, contexto.getAnnotation().mensagem());
        }
    }
}