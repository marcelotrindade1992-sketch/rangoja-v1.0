package br.udesc.ceavi.rangoja.padroes.singleton;

import java.util.concurrent.atomic.AtomicLong;

public final class GeradorIdentificadoresPedido implements IdentificadorPedido {
    private static final GeradorIdentificadoresPedido INSTANCIA = new GeradorIdentificadoresPedido();
    private final AtomicLong sequencia = new AtomicLong(0);

    private GeradorIdentificadoresPedido() {
    }

    public static GeradorIdentificadoresPedido getInstance() {
        return INSTANCIA;
    }

    @Override
    public String proximoId() {
        return String.format("PED-%06d", sequencia.incrementAndGet());
    }
}
