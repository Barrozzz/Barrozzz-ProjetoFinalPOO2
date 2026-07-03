package validation_test;

import validador.annotations.Email;
import validador.annotations.Minimo;
import validador.annotations.Obrigatorio;
import validador.grupos.Criacao;

public class Usuario {

    @Obrigatorio(grupos = Criacao.class)
    private String nome;

    @Email
    private String email;

    @Minimo(18)
    private int idade;

    public Usuario(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }
}