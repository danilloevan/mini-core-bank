package br.ufc.poo.banco.domain.model.cliente;

import br.ufc.poo.banco.domain.exception.NegocioException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PJ")
public class PessoaJuridica extends Cliente {

    public static final int TAMANHO_CNPJ = 14;

    @Column(name = "razao_social", length = 150)
    private String razaoSocial;

    protected PessoaJuridica() {
        super();
    }

    public PessoaJuridica(String nomeFantasia, String cnpj, String email, String razaoSocial, Endereco endereco) {
        super(nomeFantasia, cnpj, email, endereco);
        if (razaoSocial == null || razaoSocial.isBlank()) {
            throw new NegocioException("A razão social é obrigatória para Pessoa Jurídica.");
        }
        this.razaoSocial = razaoSocial;
        if (!validarDocumento()) {
            throw new NegocioException("CNPJ inválido. O CNPJ deve conter 14 dígitos numéricos.");
        }
    }

    public static boolean validarCnpj(String cnpj) {
        if (cnpj == null) {
            return false;
        }
        String digitos = cnpj.replaceAll("\\D", "");
        if (digitos.length() != TAMANHO_CNPJ) {
            return false;
        }
        char primeiro = digitos.charAt(0);
        for (int i = 1; i < digitos.length(); i++) {
            if (digitos.charAt(i) != primeiro) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean validarDocumento() {
        return validarCnpj(this.documento);
    }

    @Override
    public boolean isIsentoTarifaPix() {
        return false;
    }

    @Override
    public String obterTipoCliente() {
        return "PJ";
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }
}
