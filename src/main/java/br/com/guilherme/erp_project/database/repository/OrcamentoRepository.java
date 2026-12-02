package br.com.guilherme.erp_project.database.repository;

import br.com.guilherme.erp_project.database.model.Orcamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrcamentoRepository extends JpaRepository<Orcamento, Long> {
}
