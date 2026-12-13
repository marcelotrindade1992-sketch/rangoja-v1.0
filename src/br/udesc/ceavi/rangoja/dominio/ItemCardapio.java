package br.udesc.ceavi.rangoja.dominio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class ItemCardapio {
    private final String codigo;
    private final String nome;
    private final String descricao;
    private final BigDecimal preco;
    private final CategoriaItem categoria;
    private final int tempoPreparoMinutos;

    public ItemCardapio(String codigo, String nome, String descricao,
                        BigDecimal preco, CategoriaItem categoria,
                        int tempoPreparoMinutos) {
        this.codigo = exigirTexto(codigo, "código");
        this.nome = exigirTexto(nome, "nome");
        this.descricao = exigirTexto(descricao, "descrição");
        Objects.requireNonNull(preco, "preço não pode ser nulo");
        if (preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }
        this.preco = preco.setScale(2, RoundingMode.HALF_UP);
        this.categoria = Objects.requireNonNull(categoria, "categoria não pode ser nula");
        if (tempoPreparoMinutos < 0) {
            throw new IllegalArgumentException("O tempo de preparo não pode ser negativo.");
        }
        this.tempoPreparoMinutos = tempoPreparoMinutos;
    }

    private static String exigirTexto(String valor, String campo) {
        Objects.requireNonNull(valor, campo + " não pode ser nulo");
        if (valor.isBlank()) {
            throw new IllegalArgumentException(campo + " não pode ficar vazio.");
        }
        return valor.trim();
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public BigDecimal getPreco() { return preco; }
    public CategoriaItem getCategoria() { return categoria; }
    public int getTempoPreparoMinutos() { return tempoPreparoMinutos; }

    @Override
    public String toString() {
        return codigo + " - " + nome + " (" + categoria + ") - R$ " + preco
                + " | preparo: " + tempoPreparoMinutos + " min";
    }
}
