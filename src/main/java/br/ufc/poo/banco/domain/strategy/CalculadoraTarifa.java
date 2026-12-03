package br.ufc.poo.banco.domain.strategy;

import java.math.BigDecimal;

public interface CalculadoraTarifa {

    BigDecimal calcularTarifa(BigDecimal valorTransacao);
}
