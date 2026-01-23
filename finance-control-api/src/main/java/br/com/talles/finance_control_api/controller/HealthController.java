package br.com.talles.finance_control_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/api/v1/health")
    public String health() {
        return "API Finance Control rodando com sucesso 🚀";
    }
}
