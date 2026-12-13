package br.udesc.ceavi.rangoja.padroes.abstractfactory;

import br.udesc.ceavi.rangoja.dominio.Pedido;

public final class PagFacilComprovante implements GeradorComprovante {
    @Override
    public String gerar(Pedido pedido, ResultadoPagamento resultado) {
        return "Comprovante PagFácil | Pedido: " + pedido.getIdentificador()
                + " | Cliente: " + pedido.getCliente().getNome()
                + " | Total: R$ " + pedido.calcularTotal()
                + " | Autorização: " + resultado.getCodigoAutorizacao();
    }
}
