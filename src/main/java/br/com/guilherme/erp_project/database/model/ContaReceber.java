package br.com.guilherme.erp_project.database.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "contas_receber")
@Data
public class ContaReceber {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private LocalDate vencimento;

    @Column(nullable = false)
    private String status;

    @OneToOne
    @JoinColumn(name = "orcamentos_id") // cria a coluna de chave estrangeira (Foreign Key) na tabela contas_receber apontando para o id do orçamento.
    private Orcamento orcamentos;

}
