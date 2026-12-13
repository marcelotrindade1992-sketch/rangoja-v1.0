package br.udesc.ceavi.rangoja.padroes.abstractfactory;

import br.udesc.ceavi.rangoja.dominio.Pedido;

import java.math.BigDecimal;

public final class BancoDoValeProcessador implements ProcessadorPagamento {
    @Override
    public ResultadoPagamento processar(Pedido pedido) {
        if (pedido.calcularTotal().compareTo(BigDecimal.ZERO) <= 0) {
            return ResultadoPagamento.reprovado("O valor do pedido deve ser positivo.");
        }
        return ResultadoPagamento.aprovado("Pagamento aprovado pelo Banco do Vale.", "BV-" + pedido.getIdentificador());
    }
}
