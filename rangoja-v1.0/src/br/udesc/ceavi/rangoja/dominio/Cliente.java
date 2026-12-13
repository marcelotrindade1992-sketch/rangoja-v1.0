package br.udesc.ceavi.rangoja.dominio;

import java.util.Objects;

public final class Cliente {
    private final String nome;
    private final String email;

    public Cliente(String nome, String email) {
        this.nome = exigirTexto(nome, "nome");
        this.email = exigirTexto(email, "e-mail");
    }

    private static String exigirTexto(String valor, String campo) {
        Objects.requireNonNull(valor, campo + " não pode ser nulo");
        if (valor.isBlank()) {
            throw new IllegalArgumentException(campo + " não pode ficar vazio.");
        }
        return valor.trim();
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}
