package br.ufc.poo.banco.dto;

import br.ufc.poo.banco.domain.model.transacao.Transacao;
import br.ufc.poo.banco.domain.model.transacao.TransacaoPix;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoResponse(
        Long id,
        String tipoTransacao,
        BigDecimal valor,
        BigDecimal tarifa,
        LocalDateTime dataHora,
        String descricao,
        String contaOrigemNumero,
        String contaDestinoNumero,
        String endToEndId,
        String codigoAutenticacao,
        String resumoComprovante
) {
    public static TransacaoResponse deEntidade(Transacao t) {
        String origem = t.getContaOrigem() != null ? t.getContaOrigem().getNumeroConta() : null;
        String destino = t.getContaDestino() != null ? t.getContaDestino().getNumeroConta() : null;
        String e2e = null;
        if (t instanceof TransacaoPix) {
            e2e = ((TransacaoPix) t).getEndToEndId();
        }
        String auth = t.getComprovante() != null ? t.getComprovante().getCodigoAutenticacao() : null;
        String resumo = t.getComprovante() != null ? t.getComprovante().getResumoOperacao() : null;

        return new TransacaoResponse(
                t.getId(),
                t.obterTipoTransacao(),
                t.getValor(),
                t.getTarifa(),
                t.getDataHora(),
                t.getDescricao(),
                origem,
                destino,
                e2e,
                auth,
                resumo
        );
    }
}
