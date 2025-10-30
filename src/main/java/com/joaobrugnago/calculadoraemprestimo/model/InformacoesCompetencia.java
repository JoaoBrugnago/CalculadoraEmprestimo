package com.joaobrugnago.calculadoraemprestimo.model;

import java.time.LocalDate;

public class InformacoesCompetencia {
    private LocalDate data;
    private boolean ehPagamento;

    public InformacoesCompetencia(LocalDate data, boolean ehPagamento) {
        this.data = data;
        this.ehPagamento = ehPagamento;
    }

    public LocalDate getData() {
        return data;
    }

    public boolean isEhPagamento() {
        return ehPagamento;
    }
}
