package validador.regras;

import validador.annotations.Email;
import validador.core.ContextoValidacao;
import validador.model.ResultadoValidacao;

public class RegraEmail implements RegraValidacao<Email> {

    @Override
    public void validar(ContextoValidacao<Email> contexto, ResultadoValidacao resultado) {
        Object valor = contexto.getValor();

        if (valor != null && !valor.toString().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            resultado.adicionarErro(contexto.getCampo().getName(), valor, contexto.getAnnotation().mensagem());
        }
    }
}