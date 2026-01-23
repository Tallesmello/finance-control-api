package br.com.talles.finance_control_api.controller;

import br.com.talles.finance_control_api.model.Despesa;
import br.com.talles.finance_control_api.service.DespesaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/despesas")
public class DespesaController {

    private final DespesaService service;

    public DespesaController(DespesaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Despesa> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public Despesa criar(@Valid @RequestBody Despesa despesa) {
        return service.salvar(despesa);
    }
}