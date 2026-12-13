package br.udesc.ceavi.rangoja.padroes.factorymethod;

import br.udesc.ceavi.rangoja.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.rangoja.dominio.Cliente;
import br.udesc.ceavi.rangoja.dominio.Pedido;
import br.udesc.ceavi.rangoja.dominio.Restaurante;
import br.udesc.ceavi.rangoja.padroes.singleton.IdentificadorPedido;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class CriadorPedido {
    private final IdentificadorPedido geradorIds;
    protected final ConfiguracaoPlataforma configuracao;

    protected CriadorPedido(IdentificadorPedido geradorIds, ConfiguracaoPlataforma configuracao) {
        this.geradorIds = Objects.requireNonNull(geradorIds, "gerador de IDs não pode ser nulo");
        this.configuracao = Objects.requireNonNull(configuracao, "configuração não pode ser nula");
    }

    public final Pedido criarPedido(Cliente cliente, Restaurante restaurante) {
        Objects.requireNonNull(cliente, "cliente não pode ser nulo");
        Objects.requireNonNull(restaurante, "restaurante não pode ser nulo");
        return instanciarPedido(geradorIds.proximoId(), cliente, restaurante);
    }

    protected abstract Pedido instanciarPedido(String id, Cliente cliente, Restaurante restaurante);

    protected Pedido novoPedido(String id, Cliente cliente, Restaurante restaurante,
                                br.udesc.ceavi.rangoja.dominio.CanalVenda canal,
                                boolean possuiEntrega, BigDecimal taxaAtendimento) {
        return new Pedido(id, cliente, restaurante, canal, possuiEntrega,
                configuracao.getTaxaServicoPercentual(), taxaAtendimento);
    }
}
