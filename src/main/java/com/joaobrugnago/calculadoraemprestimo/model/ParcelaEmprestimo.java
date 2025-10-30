package com.joaobrugnago.calculadoraemprestimo.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ParcelaEmprestimo {
    private LocalDate dataCompetencia;
    private BigDecimal valorEmprestimo;
    private BigDecimal saldoDevedor;
    private String consolidada;
    private BigDecimal total;
    private BigDecimal amortizacao;
    private BigDecimal saldo;
    private BigDecimal provisao;
    private BigDecimal acumulado;
    private BigDecimal pago;

    public ParcelaEmprestimo(){}

    public ParcelaEmprestimo(LocalDate dataCompetencia, BigDecimal valorEmprestimo, BigDecimal saldoDevedor,
                             String consolidada, BigDecimal total, BigDecimal amortizacao, BigDecimal saldo,
                             BigDecimal provisao, BigDecimal acumulado, BigDecimal pago) {
        this.dataCompetencia = dataCompetencia;
        this.valorEmprestimo = valorEmprestimo;
        this.saldoDevedor = saldoDevedor;
        this.consolidada = consolidada;
        this.total = total;
        this.amortizacao = amortizacao;
        this.saldo = saldo;
        this.provisao = provisao;
        this.acumulado = acumulado;
        this.pago = pago;
    }

    public static ParcelaEmprestimo padrao(LocalDate dataCompetencia, BigDecimal valorEmprestimo) {
        ParcelaEmprestimo p = new ParcelaEmprestimo();
        p.setDataCompetencia(dataCompetencia);
        p.setValorEmprestimo(valorEmprestimo);
        p.setSaldoDevedor(valorEmprestimo);
        p.setConsolidada("");
        p.setTotal(BigDecimal.ZERO);
        p.setAmortizacao(BigDecimal.ZERO);
        p.setSaldo(valorEmprestimo);
        p.setProvisao(BigDecimal.ZERO);
        p.setAcumulado(BigDecimal.ZERO);
        p.setPago(BigDecimal.ZERO);
        return p;
    }


    public LocalDate getDataCompetencia() {
        return dataCompetencia;
    }

    public void setDataCompetencia(LocalDate dataCompetencia) {
        this.dataCompetencia = dataCompetencia;
    }

    public BigDecimal getValorEmprestimo() {
        return valorEmprestimo;
    }

    public void setValorEmprestimo(BigDecimal valorEmprestimo) {
        this.valorEmprestimo = valorEmprestimo;
    }

    public BigDecimal getSaldoDevedor() {
        return saldoDevedor;
    }

    public void setSaldoDevedor(BigDecimal saldoDevedor) {
        this.saldoDevedor = saldoDevedor;
    }

    public String getConsolidada() {
        return consolidada;
    }

    public void setConsolidada(String consolidada) {
        this.consolidada = consolidada;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getAmortizacao() {
        return amortizacao;
    }

    public void setAmortizacao(BigDecimal amortizacao) {
        this.amortizacao = amortizacao;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public BigDecimal getProvisao() {
        return provisao;
    }

    public void setProvisao(BigDecimal provisao) {
        this.provisao = provisao;
    }

    public BigDecimal getAcumulado() {
        return acumulado;
    }

    public void setAcumulado(BigDecimal acumulado) {
        this.acumulado = acumulado;
    }

    public BigDecimal getPago() {
        return pago;
    }

    public void setPago(BigDecimal pago) {
        this.pago = pago;
    }

    public String getDataCompetenciaFormatada() {
        return dataCompetencia != null
                ? dataCompetencia.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                : "";
    }
}
