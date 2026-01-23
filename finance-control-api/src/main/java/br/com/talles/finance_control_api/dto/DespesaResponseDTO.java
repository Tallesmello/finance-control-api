package br.com.talles.finance_control_api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DespesaResponseDTO {

    private Long id;
    private String descricao;
    private BigDecimal valor;
    private LocalDate data;

    public DespesaResponseDTO(Long id, String descricao, BigDecimal valor, LocalDate data) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }

    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }
}
