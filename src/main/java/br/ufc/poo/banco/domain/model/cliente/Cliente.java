package br.ufc.poo.banco.domain.model.cliente;

import br.ufc.poo.banco.domain.exception.NegocioException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name = "clientes")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_cliente", discriminatorType = DiscriminatorType.STRING)
public abstract class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 150)
    protected String nome;

    @Column(name = "documento", nullable = false, unique = true, length = 20)
    protected String documento;

    @Column(name = "email", nullable = false, length = 120)
    protected String email;

    @Embedded
    private Endereco endereco;

    protected Cliente() {
    }

    protected Cliente(String nome, String documento, String email, Endereco endereco) {
        if (nome == null || nome.isBlank()) {
            throw new NegocioException("O nome do cliente é obrigatório.");
        }
        if (endereco == null) {
            throw new NegocioException("O endereço do cliente é obrigatório.");
        }
        this.nome = nome;
        this.documento = documento != null ? documento.replaceAll("\\D", "") : "";
        this.email = email;
        this.endereco = endereco;
    }

    public abstract boolean validarDocumento();

    public abstract boolean isIsentoTarifaPix();

    public abstract String obterTipoCliente();

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        if (endereco == null) {
            throw new NegocioException("O endereço não pode ser nulo.");
        }
        this.endereco = endereco;
    }
}
