package br.com.talles.finance_control_api.controller;

import br.com.talles.finance_control_api.dto.DespesaRequestDTO;
import br.com.talles.finance_control_api.dto.DespesaResponseDTO;
import br.com.talles.finance_control_api.service.DespesaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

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
    public Page<DespesaResponseDTO> listar(
            @PageableDefault(size = 5, sort = "data") Pageable pageable
    ) {
        return service.listarTodas(pageable);
    }
}