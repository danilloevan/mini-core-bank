package br.ufc.poo.banco.dto;

import br.ufc.poo.banco.domain.model.conta.TipoChavePix;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CadastrarChavePixRequest(
        @NotNull(message = "O tipo da chave PIX é obrigatório") TipoChavePix tipo,
        @NotBlank(message = "O valor da chave PIX é obrigatório") String valor
) {
}
