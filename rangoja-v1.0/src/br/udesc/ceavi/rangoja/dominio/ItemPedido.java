package br.udesc.ceavi.rangoja.dominio;

import java.math.BigDecimal;
import java.util.Objects;

public final class ItemPedido {
    private final ItemCardapio item;
    private final int quantidade;

    public ItemPedido(ItemCardapio item, int quantidade) {
        this.item = Objects.requireNonNull(item, "item não pode ser nulo");
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.quantidade = quantidade;
    }

    public BigDecimal calcularTotal() {
        return item.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }

    public ItemCardapio getItem() { return item; }
    public int getQuantidade() { return quantidade; }
}
