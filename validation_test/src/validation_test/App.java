package validation_test;

import validador.core.ValidadorObjeto;
import validador.grupos.Criacao;
import validador.model.ResultadoValidacao;

public class App {

    public static void main(String[] args) {
        Usuario usuario = new Usuario(null, "teste", 15);
        ResultadoValidacao resultado = new ValidadorObjeto().validar(usuario, Criacao.class);

        if (resultado.isValido()) {
            System.out.println("Usuario valido");
            return;
        }

        System.out.println("Usuario possui erros:");
        resultado.getErros().forEach(erro ->
                System.out.println(erro.getCampo() + " - " + erro.getMensagem())
        );
    }
}