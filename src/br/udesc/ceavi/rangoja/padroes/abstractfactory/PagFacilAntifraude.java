package br.udesc.ceavi.rangoja.padroes.abstractfactory;

import br.udesc.ceavi.rangoja.dominio.Pedido;

import java.math.BigDecimal;

public final class PagFacilAntifraude implements ValidadorAntifraude {
    @Override
    public boolean validar(Pedido pedido) {
        return !pedido.getItens().isEmpty()
                && pedido.calcularTotal().compareTo(new BigDecimal("1000.00")) <= 0;
    }
}
