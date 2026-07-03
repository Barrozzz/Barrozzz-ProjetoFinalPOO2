package validador.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ResultadoValidacao {

    private final List<ErroValidacao> erros = new ArrayList<>();

        public void adicionarErro(String campo, Object valorRecebido, String mensagem) {
        erros.add(new ErroValidacao(campo, valorRecebido, mensagem));
    }

        public boolean isValido() {
        return erros.isEmpty();
    }

        public List<ErroValidacao> getErros() {
        return Collections.unmodifiableList(erros);
    }
}