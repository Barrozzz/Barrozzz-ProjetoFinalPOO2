package validador.regras;

import validador.annotations.Obrigatorio;
import validador.core.ContextoValidacao;
import validador.model.ResultadoValidacao;

public class RegraObrigatorio implements RegraValidacao<Obrigatorio> {

    @Override
    public void validar(ContextoValidacao<Obrigatorio> contexto, ResultadoValidacao resultado) {
        Object valor = contexto.getValor();

        if (valor == null || valor.toString().trim().isEmpty()) {
            resultado.adicionarErro(contexto.getCampo().getName(), valor, contexto.getAnnotation().mensagem());
        }
    }
}