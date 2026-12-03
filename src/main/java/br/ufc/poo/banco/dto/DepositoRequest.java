package br.ufc.poo.banco.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record DepositoRequest(
        @NotNull(message = "O ID da conta de destino é obrigatório") Long contaDestinoId,
        @NotNull(message = "O valor é obrigatório") @Positive(message = "O valor deve ser positivo") BigDecimal valor,
        String canalDeposito,
        String descricao
) {
}
