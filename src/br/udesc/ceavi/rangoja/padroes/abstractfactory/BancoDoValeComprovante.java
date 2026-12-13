package br.udesc.ceavi.rangoja.padroes.abstractfactory;

import br.udesc.ceavi.rangoja.dominio.Pedido;

public final class BancoDoValeComprovante implements GeradorComprovante {
    @Override
    public String gerar(Pedido pedido, ResultadoPagamento resultado) {
        return "Comprovante Banco do Vale | Pedido: " + pedido.getIdentificador()
                + " | Cliente: " + pedido.getCliente().getNome()
                + " | Total: R$ " + pedido.calcularTotal()
                + " | Autorização: " + resultado.getCodigoAutorizacao();
    }
}
