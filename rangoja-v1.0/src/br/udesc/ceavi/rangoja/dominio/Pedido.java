package br.udesc.ceavi.rangoja.dominio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Pedido {
    private final String identificador;
    private final Cliente cliente;
    private final Restaurante restaurante;
    private final CanalVenda canalVenda;
    private final boolean possuiEntrega;
    private final BigDecimal taxaServicoPercentual;
    private final BigDecimal taxaAtendimento;
    private final List<ItemPedido> itens = new ArrayList<>();

    public Pedido(String identificador, Cliente cliente, Restaurante restaurante,
                  CanalVenda canalVenda, boolean possuiEntrega,
                  BigDecimal taxaServicoPercentual, BigDecimal taxaAtendimento) {
        this.identificador = exigirTexto(identificador, "identificador");
        this.cliente = Objects.requireNonNull(cliente, "cliente não pode ser nulo");
        this.restaurante = Objects.requireNonNull(restaurante, "restaurante não pode ser nulo");
        this.canalVenda = Objects.requireNonNull(canalVenda, "canal de venda não pode ser nulo");
        this.possuiEntrega = possuiEntrega;
        this.taxaServicoPercentual = validarValorNaoNegativo(taxaServicoPercentual, "taxa de serviço");
        this.taxaAtendimento = validarValorNaoNegativo(taxaAtendimento, "taxa de atendimento")
                .setScale(2, RoundingMode.HALF_UP);
    }

    public void adicionarItem(ItemCardapio item, int quantidade) {
        Objects.requireNonNull(item, "item não pode ser nulo");
        if (!restaurante.possuiItem(item)) {
            throw new IllegalArgumentException("O item não pertence ao cardápio deste restaurante.");
        }
        itens.add(new ItemPedido(item, quantidade));
    }

    public BigDecimal calcularSubtotal() {
        return itens.stream()
                .map(ItemPedido::calcularTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularTaxaServico() {
        return calcularSubtotal().multiply(taxaServicoPercentual)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularTotal() {
        return calcularSubtotal().add(calcularTaxaServico()).add(taxaAtendimento)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public String getIdentificador() { return identificador; }
    public Cliente getCliente() { return cliente; }
    public Restaurante getRestaurante() { return restaurante; }
    public CanalVenda getCanalVenda() { return canalVenda; }
    public boolean possuiEntrega() { return possuiEntrega; }
    public BigDecimal getTaxaServicoPercentual() { return taxaServicoPercentual; }
    public BigDecimal getTaxaAtendimento() { return taxaAtendimento; }

    private static String exigirTexto(String valor, String campo) {
        Objects.requireNonNull(valor, campo + " não pode ser nulo");
        if (valor.isBlank()) {
            throw new IllegalArgumentException(campo + " não pode ficar vazio.");
        }
        return valor.trim();
    }

    private static BigDecimal validarValorNaoNegativo(BigDecimal valor, String campo) {
        Objects.requireNonNull(valor, campo + " não pode ser nulo");
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("A " + campo + " não pode ser negativa.");
        }
        return valor;
    }
}
