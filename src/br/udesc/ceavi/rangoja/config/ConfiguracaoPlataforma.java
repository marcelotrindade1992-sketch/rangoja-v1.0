package br.udesc.ceavi.rangoja.config;

import java.math.BigDecimal;
import java.util.Objects;

public final class ConfiguracaoPlataforma {
    private final BigDecimal taxaServicoPercentual;
    private final BigDecimal raioMaximoEntregaKm;

    public ConfiguracaoPlataforma(BigDecimal taxaServicoPercentual, BigDecimal raioMaximoEntregaKm) {
        this.taxaServicoPercentual = validarNaoNegativo(taxaServicoPercentual, "taxa de serviço");
        this.raioMaximoEntregaKm = validarNaoNegativo(raioMaximoEntregaKm, "raio máximo de entrega");
    }

    public static ConfiguracaoPlataforma padrao() {
        return new ConfiguracaoPlataforma(new BigDecimal("0.05"), new BigDecimal("15.0"));
    }

    public BigDecimal getTaxaServicoPercentual() { return taxaServicoPercentual; }
    public BigDecimal getRaioMaximoEntregaKm() { return raioMaximoEntregaKm; }

    private static BigDecimal validarNaoNegativo(BigDecimal valor, String campo) {
        Objects.requireNonNull(valor, campo + " não pode ser nulo");
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(campo + " não pode ser negativo.");
        }
        return valor;
    }
}
