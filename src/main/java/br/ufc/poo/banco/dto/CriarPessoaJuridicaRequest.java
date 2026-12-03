package br.ufc.poo.banco.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CriarPessoaJuridicaRequest(
        @NotBlank(message = "O nome fantasia é obrigatório") String nomeFantasia,
        @NotBlank(message = "O CNPJ é obrigatório") String cnpj,
        @NotBlank(message = "O e-mail é obrigatório") @Email(message = "E-mail inválido") String email,
        @NotBlank(message = "A razão social é obrigatória") String razaoSocial,
        @NotBlank(message = "O logradouro é obrigatório") String logradouro,
        @NotBlank(message = "A cidade é obrigatória") String cidade,
        @NotBlank(message = "A UF é obrigatória") String uf,
        @NotBlank(message = "O CEP é obrigatório") String cep
) {
}
