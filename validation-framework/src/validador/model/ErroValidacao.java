package validador.model;

public class ErroValidacao {

    private final String campo;
    private final Object valorRecebido;
    private final String mensagem;

        public ErroValidacao(String campo, Object valorRecebido, String mensagem) {
        this.campo = campo;
        this.valorRecebido = valorRecebido;
        this.mensagem = mensagem;
    }

        public String getCampo() {
        return campo;
    }

        public Object getValorRecebido() {
        return valorRecebido;
    }

        public String getMensagem() {
        return mensagem;
    }
}