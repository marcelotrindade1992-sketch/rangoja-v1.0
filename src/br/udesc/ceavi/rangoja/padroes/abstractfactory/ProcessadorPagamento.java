package br.udesc.ceavi.rangoja.padroes.abstractfactory;

import br.udesc.ceavi.rangoja.dominio.Pedido;

public interface ProcessadorPagamento {
    ResultadoPagamento processar(Pedido pedido);
}
