package br.ufc.poo.banco.domain.export;

import br.ufc.poo.banco.domain.model.conta.Conta;
import br.ufc.poo.banco.domain.model.transacao.Transacao;

import java.util.List;

public interface ExportadorExtrato {

    String exportar(Conta conta, List<Transacao> transacoes);
}
