package br.com.talles.finance_control_api.controller;

import br.com.talles.finance_control_api.dto.DespesaRequestDTO;
import br.com.talles.finance_control_api.dto.DespesaResponseDTO;
import br.com.talles.finance_control_api.model.Despesa;
import br.com.talles.finance_control_api.service.DespesaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/despesas")
public class DespesaController {

    private final DespesaService service;

    public DespesaController(DespesaService service) {
        this.service = service;
    }

    @PostMapping
    public DespesaResponseDTO criar(@Valid @RequestBody DespesaRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<DespesaResponseDTO> listar() {
        return service.listarTodas();
    }
}