package br.udesc.ceavi.rangoja.padroes.abstractfactory;

public final class ResultadoPagamento {
    private final boolean aprovado;
    private final String mensagem;
    private final String codigoAutorizacao;

    private ResultadoPagamento(boolean aprovado, String mensagem, String codigoAutorizacao) {
        this.aprovado = aprovado;
        this.mensagem = mensagem;
        this.codigoAutorizacao = codigoAutorizacao;
    }

    public static ResultadoPagamento aprovado(String mensagem, String codigoAutorizacao) {
        return new ResultadoPagamento(true, mensagem, codigoAutorizacao);
    }

    public static ResultadoPagamento reprovado(String mensagem) {
        return new ResultadoPagamento(false, mensagem, "-");
    }

    public boolean isAprovado() { return aprovado; }
    public String getMensagem() { return mensagem; }
    public String getCodigoAutorizacao() { return codigoAutorizacao; }
}
