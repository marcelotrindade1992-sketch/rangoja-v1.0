package br.udesc.ceavi.rangoja.dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Restaurante {
    private final String nome;
    private final String endereco;
    private final List<ItemCardapio> cardapio = new ArrayList<>();

    public Restaurante(String nome, String endereco) {
        this.nome = exigirTexto(nome, "nome do restaurante");
        this.endereco = exigirTexto(endereco, "endereço");
    }

    public void adicionarItem(ItemCardapio item) {
        Objects.requireNonNull(item, "item não pode ser nulo");
        boolean codigoJaExiste = cardapio.stream()
                .anyMatch(cadastrado -> cadastrado.getCodigo().equalsIgnoreCase(item.getCodigo()));
        if (codigoJaExiste) {
            throw new IllegalArgumentException("Já existe um item com o código " + item.getCodigo());
        }
        cardapio.add(item);
    }

    public boolean possuiItem(ItemCardapio item) {
        return cardapio.contains(item);
    }

    public List<ItemCardapio> getCardapio() {
        return Collections.unmodifiableList(cardapio);
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }

    private static String exigirTexto(String valor, String campo) {
        Objects.requireNonNull(valor, campo + " não pode ser nulo");
        if (valor.isBlank()) {
            throw new IllegalArgumentException(campo + " não pode ficar vazio.");
        }
        return valor.trim();
    }
}
