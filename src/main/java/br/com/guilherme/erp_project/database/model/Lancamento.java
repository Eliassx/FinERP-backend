package br.com.guilherme.erp_project.database.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.math.BigDecimal;

@Entity // avisa o JPA/Hibernate que essa classe representa uma tabela no banco de dados.
@Table(name = "lancamentos") // define o nome exato que a tabela terá no banco H2.
@Data // gera automaticamente getters, setters, toString, equals e hashCode.

public class Lancamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // diz ao banco para gerar o número do ID automaticamente (1, 2, 3...) a cada novo registro.
    private Long id;

    @Column(nullable = false)
    private LocalDate data;

    @Column(nullable = false)
    private String descricao;

    private String categoria;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private BigDecimal valor;

}
