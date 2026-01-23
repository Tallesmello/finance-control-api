package br.com.talles.finance_control_api.service;

import br.com.talles.finance_control_api.dto.DespesaRequestDTO;
import br.com.talles.finance_control_api.dto.DespesaResponseDTO;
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

    public List<DespesaResponseDTO> listarTodas() {
        return repository.findAll()
                .stream()
                .map(d -> new DespesaResponseDTO(
                        d.getId(),
                        d.getDescricao(),
                        d.getValor(),
                        d.getData()
                ))
                .toList();
    }

    public DespesaResponseDTO salvar(DespesaRequestDTO dto) {

        Despesa despesa = new Despesa(
                dto.getDescricao(),
                dto.getValor(),
                dto.getData()
        );

        Despesa salva = repository.save(despesa);

        return new DespesaResponseDTO(
                salva.getId(),
                salva.getDescricao(),
                salva.getValor(),
                salva.getData()
        );
    }
}