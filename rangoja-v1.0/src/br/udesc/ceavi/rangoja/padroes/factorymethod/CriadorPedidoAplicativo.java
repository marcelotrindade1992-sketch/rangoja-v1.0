package br.udesc.ceavi.rangoja.padroes.factorymethod;

import br.udesc.ceavi.rangoja.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.rangoja.dominio.CanalVenda;
import br.udesc.ceavi.rangoja.dominio.Cliente;
import br.udesc.ceavi.rangoja.dominio.Pedido;
import br.udesc.ceavi.rangoja.dominio.Restaurante;
import br.udesc.ceavi.rangoja.padroes.singleton.IdentificadorPedido;

import java.math.BigDecimal;

public final class CriadorPedidoAplicativo extends CriadorPedido {
    public CriadorPedidoAplicativo(IdentificadorPedido geradorIds, ConfiguracaoPlataforma configuracao) {
        super(geradorIds, configuracao);
    }

    @Override
    protected Pedido instanciarPedido(String id, Cliente cliente, Restaurante restaurante) {
        return novoPedido(id, cliente, restaurante, CanalVenda.APLICATIVO, true, BigDecimal.ZERO);
    }
}
