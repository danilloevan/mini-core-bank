package br.ufc.poo.banco.dto;

import br.ufc.poo.banco.domain.model.conta.ChavePix;

public record ChavePixResponse(
        Long id,
        String tipo,
        String valor,
        Long contaId,
        String numeroConta,
        String titularNome
) {
    public static ChavePixResponse deEntidade(ChavePix chave) {
        return new ChavePixResponse(
                chave.getId(),
                chave.getTipo().name(),
                chave.getValor(),
                chave.getConta().getId(),
                chave.getConta().getNumeroConta(),
                chave.getConta().getTitular().getNome()
        );
    }
}
