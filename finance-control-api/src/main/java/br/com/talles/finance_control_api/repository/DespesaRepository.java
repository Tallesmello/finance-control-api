package br.com.talles.finance_control_api.repository;

import br.com.talles.finance_control_api.model.Despesa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DespesaRepository extends JpaRepository<Despesa, Long> {
}
