package br.ufc.poo.banco.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PixRequest(
        @NotNull(message = "O ID da conta de origem é obrigatório") Long contaOrigemId,
        @NotBlank(message = "A chave PIX de destino é obrigatória") String chavePixDestino,
        @NotNull(message = "O valor é obrigatório") @Positive(message = "O valor deve ser positivo") BigDecimal valor,
        String descricao
) {
}
