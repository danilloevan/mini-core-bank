package br.ufc.poo.banco.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AbrirContaRequest(
        @NotNull(message = "O ID do cliente titular é obrigatório") Long clienteId,
        @NotNull(message = "O ID da agência é obrigatório") Long agenciaId,
        @NotBlank(message = "O tipo da conta (CORRENTE ou EMPRESARIAL) é obrigatório") String tipoConta
) {
}
