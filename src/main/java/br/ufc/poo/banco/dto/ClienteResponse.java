package br.ufc.poo.banco.dto;

import br.ufc.poo.banco.domain.model.cliente.Cliente;
import br.ufc.poo.banco.domain.model.cliente.PessoaFisica;
import br.ufc.poo.banco.domain.model.cliente.PessoaJuridica;

import java.time.LocalDate;

public record ClienteResponse(
        Long id,
        String tipoCliente,
        String nome,
        String documento,
        String email,
        LocalDate dataNascimento,
        String razaoSocial,
        String enderecoCompleto,
        boolean isentoTarifaPix
) {
    public static ClienteResponse deEntidade(Cliente cliente) {
        LocalDate dataNasc = null;
        String razao = null;

        if (cliente instanceof PessoaFisica) {
            dataNasc = ((PessoaFisica) cliente).getDataNascimento();
        } else if (cliente instanceof PessoaJuridica) {
            razao = ((PessoaJuridica) cliente).getRazaoSocial();
        }

        return new ClienteResponse(
                cliente.getId(),
                cliente.obterTipoCliente(),
                cliente.getNome(),
                cliente.getDocumento(),
                cliente.getEmail(),
                dataNasc,
                razao,
                cliente.getEndereco().formatarEnderecoCompleto(),
                cliente.isIsentoTarifaPix()
        );
    }
}
