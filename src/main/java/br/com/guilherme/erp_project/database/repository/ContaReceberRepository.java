package br.com.guilherme.erp_project.database.repository;

import br.com.guilherme.erp_project.database.model.ContaReceber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContaReceberRepository extends JpaRepository<ContaReceber, Long>{
    List<ContaReceber> findByStatus(String status);
}
