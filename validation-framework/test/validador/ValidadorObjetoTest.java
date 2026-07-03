package validador;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import validador.annotations.Email;
import validador.annotations.Maximo;
import validador.annotations.Minimo;
import validador.annotations.Obrigatorio;
import validador.core.ValidadorObjeto;
import validador.grupos.Criacao;
import validador.model.ResultadoValidacao;

public class ValidadorObjetoTest {

    static class UsuarioTeste {
        @Obrigatorio(grupos = Criacao.class)
        String nome;

        @Email
        String email;

        @Minimo(18)
        int idade;

        @Maximo(100)
        int pontuacao;
    }

    @Test
    public void deveAplicarRegrasPadrao() {
        UsuarioTeste usuario = new UsuarioTeste();
        usuario.email = "email_invalido";
        usuario.idade = 15;
        usuario.pontuacao = 130;

        ResultadoValidacao resultado = new ValidadorObjeto().validar(usuario);

        assertFalse(resultado.isValido());
        assertEquals(3, resultado.getErros().size());
    }

    @Test
    public void deveConsiderarGrupoDeCriacao() {
        UsuarioTeste usuario = new UsuarioTeste();
        usuario.email = "email_invalido";
        usuario.idade = 15;
        usuario.pontuacao = 80;

        ResultadoValidacao resultado = new ValidadorObjeto().validar(usuario, Criacao.class);

        assertFalse(resultado.isValido());
        assertEquals(3, resultado.getErros().size());
        assertEquals("nome", resultado.getErros().get(0).getCampo());
    }

    @Test
    public void deveAceitarObjetoValido() {
        UsuarioTeste usuario = new UsuarioTeste();
        usuario.nome = "Enzo";
        usuario.email = "enzo@email.com";
        usuario.idade = 20;
        usuario.pontuacao = 80;

        ResultadoValidacao resultado = new ValidadorObjeto().validar(usuario, Criacao.class);

        assertTrue(resultado.isValido());
    }
}