package br.ufc.poo.banco.domain.model.transacao;

import br.ufc.poo.banco.domain.exception.NegocioException;
import br.ufc.poo.banco.domain.model.conta.Conta;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Entity
@DiscriminatorValue("PIX")
public class TransacaoPix extends Transacao {

    public static final BigDecimal LIMITE_NOTURNO_PIX = new BigDecimal("1000.00");

    @Column(name = "chave_pix_destino", length = 120)
    private String chavePixDestino;

    @Column(name = "end_to_end_id", length = 60)
    private String endToEndId;

    protected TransacaoPix() {
        super();
    }

    public TransacaoPix(Conta contaOrigem, Conta contaDestino, BigDecimal valor, String chavePixDestino, String descricao) {
        super(valor, descricao, contaOrigem, contaDestino);
        this.chavePixDestino = chavePixDestino;
        this.endToEndId = gerarEndToEndId();
    }

    public static String gerarEndToEndId() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String sufixo = UUID.randomUUID().toString().replace("-", "").substring(0, 6).toUpperCase();
        return "E" + Conta.CODIGO_BANCO + timestamp + sufixo;
    }

    @Override
    protected void validarRegrasEspecificas() {
        if (this.contaOrigem == null || this.contaDestino == null) {
            throw new NegocioException("Conta de origem e conta de destino são obrigatórias no PIX.");
        }
        if (this.contaOrigem.getNumeroConta().equals(this.contaDestino.getNumeroConta())) {
            throw new NegocioException("Não é permitido realizar transferência PIX para a própria conta.");
        }
        int hora = this.dataHora.getHour();
        if ((hora >= 22 || hora < 6)
                && this.contaOrigem.getTitular().isIsentoTarifaPix()
                && this.valor.compareTo(LIMITE_NOTURNO_PIX) > 0) {
            throw new NegocioException(
                    "No horário noturno (22h às 6h), o limite de PIX para Pessoa Física é de R$ " + LIMITE_NOTURNO_PIX + "."
            );
        }
    }

    @Override
    protected void efetivarMovimentacao() {
        BigDecimal totalDebitoOrigem = this.valor.add(this.tarifa);
        this.contaOrigem.debitar(totalDebitoOrigem);
        this.contaDestino.creditar(this.valor);
    }

    @Override
    public String obterTipoTransacao() {
        return "PIX";
    }

    public String getChavePixDestino() {
        return chavePixDestino;
    }

    public String getEndToEndId() {
        return endToEndId;
    }
}
