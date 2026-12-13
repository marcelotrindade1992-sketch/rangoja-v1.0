package br.udesc.ceavi.rangoja.padroes.abstractfactory;

public final class PagFacilFactory implements FabricaPagamento {
    @Override public ProcessadorPagamento criarProcessador() { return new PagFacilProcessador(); }
    @Override public GeradorComprovante criarGeradorComprovante() { return new PagFacilComprovante(); }
    @Override public ValidadorAntifraude criarValidadorAntifraude() { return new PagFacilAntifraude(); }
    @Override public String getNomeProvedor() { return "PagFácil"; }
}
