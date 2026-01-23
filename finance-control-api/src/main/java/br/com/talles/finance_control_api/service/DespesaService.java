package br.com.talles.finance_control_api.service;

import br.com.talles.finance_control_api.model.Despesa;
import br.com.talles.finance_control_api.repository.DespesaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DespesaService {

    private final DespesaRepository repository;

    public DespesaService(DespesaRepository repository) {
        this.repository = repository;
    }

    public List<Despesa> listarTodas() {
        return repository.findAll();
    }

    public Despesa salvar(Despesa despesa) {
        return repository.save(despesa);
    }
}