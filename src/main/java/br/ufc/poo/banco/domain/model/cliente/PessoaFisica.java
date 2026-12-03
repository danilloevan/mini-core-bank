package br.ufc.poo.banco.domain.model.cliente;

import br.ufc.poo.banco.domain.exception.NegocioException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
@DiscriminatorValue("PF")
public class PessoaFisica extends Cliente {

    public static final int TAMANHO_CPF = 11;

    @Column(name = "data_nascimento")
    private LocalDate dataNascimento;

    protected PessoaFisica() {
        super();
    }

    public PessoaFisica(String nome, String cpf, String email, LocalDate dataNascimento, Endereco endereco) {
        super(nome, cpf, email, endereco);
        this.dataNascimento = dataNascimento;
        if (!validarDocumento()) {
            throw new NegocioException("CPF inválido. O CPF deve conter 11 dígitos numéricos.");
        }
    }

    public static boolean validarCpf(String cpf) {
        if (cpf == null) {
            return false;
        }
        String digitos = cpf.replaceAll("\\D", "");
        if (digitos.length() != TAMANHO_CPF) {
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
        return validarCpf(this.documento);
    }

    @Override
    public boolean isIsentoTarifaPix() {
        return true;
    }

    @Override
    public String obterTipoCliente() {
        return "PF";
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
