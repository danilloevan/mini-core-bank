package br.ufc.poo.banco.domain.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TarifaIsenta implements CalculadoraTarifa {

    @Override
    public BigDecimal calcularTarifa(BigDecimal valorTransacao) {
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }
}
