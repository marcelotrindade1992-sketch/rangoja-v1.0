package br.udesc.ceavi.rangoja.padroes.abstractfactory;

public interface FabricaPagamento {
    ProcessadorPagamento criarProcessador();
    GeradorComprovante criarGeradorComprovante();
    ValidadorAntifraude criarValidadorAntifraude();
    String getNomeProvedor();
}
