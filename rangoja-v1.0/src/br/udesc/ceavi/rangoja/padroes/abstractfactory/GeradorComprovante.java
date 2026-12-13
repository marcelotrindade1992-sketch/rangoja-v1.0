package br.udesc.ceavi.rangoja.padroes.abstractfactory;

import br.udesc.ceavi.rangoja.dominio.Pedido;

public interface GeradorComprovante {
    String gerar(Pedido pedido, ResultadoPagamento resultado);
}
