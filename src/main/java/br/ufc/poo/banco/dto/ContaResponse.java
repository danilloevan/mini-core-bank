package br.ufc.poo.banco.dto;

import br.ufc.poo.banco.domain.model.conta.Conta;

import java.math.BigDecimal;

public record ContaResponse(
        Long id,
        String codigoBanco,
        String codigoAgencia,
        String nomeAgencia,
        String numeroConta,
        String tipoConta,
        String status,
        BigDecimal saldo,
        BigDecimal limiteSaqueDiario,
        BigDecimal tarifaManutencao,
        Long titularId,
        String titularNome,
        String titularDocumento,
        String titularTipo
) {
    public static ContaResponse deEntidade(Conta conta) {
        return new ContaResponse(
                conta.getId(),
                Conta.CODIGO_BANCO,
                conta.getAgencia().getCodigo(),
                conta.getAgencia().getNome(),
                conta.getNumeroConta(),
                conta.obterTipoConta(),
                conta.getStatus().name(),
                conta.getSaldo(),
                conta.obterLimiteSaqueDiario(),
                conta.obterTarifaManutencao(),
                conta.getTitular().getId(),
                conta.getTitular().getNome(),
                conta.getTitular().getDocumento(),
                conta.getTitular().obterTipoCliente()
        );
    }
}
