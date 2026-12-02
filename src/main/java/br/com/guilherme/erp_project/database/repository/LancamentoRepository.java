package br.com.guilherme.erp_project.database.repository;

import br.com.guilherme.erp_project.database.model.Lancamento;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {
    List<Lancamento> findByTipo(String tipo);
}
