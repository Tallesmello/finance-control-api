package br.com.talles.finance_control_api.service;

import br.com.talles.finance_control_api.dto.DespesaRequestDTO;
import br.com.talles.finance_control_api.dto.DespesaResponseDTO;
import br.com.talles.finance_control_api.model.Despesa;
import br.com.talles.finance_control_api.repository.DespesaRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class DespesaService {

    private final DespesaRepository repository;

    public DespesaService(DespesaRepository repository) {
        this.repository = repository;
    }

    public Page<DespesaResponseDTO> listarTodas(Pageable pageable) {

        return repository.findAll(pageable)
                .map(d -> new DespesaResponseDTO(
                        d.getId(),
                        d.getDescricao(),
                        d.getValor(),
                        d.getData()
                ));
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