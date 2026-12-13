package br.udesc.ceavi.rangoja.padroes.abstractfactory;

public final class BancoDoValeFactory implements FabricaPagamento {
    @Override public ProcessadorPagamento criarProcessador() { return new BancoDoValeProcessador(); }
    @Override public GeradorComprovante criarGeradorComprovante() { return new BancoDoValeComprovante(); }
    @Override public ValidadorAntifraude criarValidadorAntifraude() { return new BancoDoValeAntifraude(); }
    @Override public String getNomeProvedor() { return "Banco do Vale"; }
}
