package br.udesc.ceavi.rangoja.aplicacao;

import br.udesc.ceavi.rangoja.dominio.Pedido;
import br.udesc.ceavi.rangoja.padroes.abstractfactory.FabricaPagamento;
import br.udesc.ceavi.rangoja.padroes.abstractfactory.GeradorComprovante;
import br.udesc.ceavi.rangoja.padroes.abstractfactory.ProcessadorPagamento;
import br.udesc.ceavi.rangoja.padroes.abstractfactory.ResultadoPagamento;
import br.udesc.ceavi.rangoja.padroes.abstractfactory.ValidadorAntifraude;

import java.util.Objects;

public final class ServicoPagamento {
    private final FabricaPagamento fabrica;
    private final ProcessadorPagamento processador;
    private final GeradorComprovante geradorComprovante;
    private final ValidadorAntifraude validadorAntifraude;

    public ServicoPagamento(FabricaPagamento fabrica) {
        this.fabrica = Objects.requireNonNull(fabrica, "fábrica de pagamento não pode ser nula");
        this.processador = fabrica.criarProcessador();
        this.geradorComprovante = fabrica.criarGeradorComprovante();
        this.validadorAntifraude = fabrica.criarValidadorAntifraude();
    }

    public String pagar(Pedido pedido) {
        Objects.requireNonNull(pedido, "pedido não pode ser nulo");
        if (!validadorAntifraude.validar(pedido)) {
            return "Pagamento recusado por validação antifraude do provedor " + fabrica.getNomeProvedor()
                    + " para o pedido " + pedido.getIdentificador() + ".";
        }

        ResultadoPagamento resultado = processador.processar(pedido);
        if (!resultado.isAprovado()) {
            return "Pagamento não aprovado: " + resultado.getMensagem();
        }
        return resultado.getMensagem() + System.lineSeparator()
                + geradorComprovante.gerar(pedido, resultado);
    }
}
