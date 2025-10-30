package com.joaobrugnago.calculadoraemprestimo.service;

import com.joaobrugnago.calculadoraemprestimo.model.InformacoesCompetencia;
import com.joaobrugnago.calculadoraemprestimo.model.ParcelaEmprestimo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class CalculadoraEmprestimoService {
    private static final BigDecimal BASE_DIAS = new BigDecimal("360");
    private static final int SCALE = 10;

    public static List<ParcelaEmprestimo> calcularEmprestimo(
            LocalDate dataInicial,
            LocalDate dataFinal,
            LocalDate primeiroPagamento,
            BigDecimal valorEmprestimo,
            BigDecimal taxaJurosPercentual
    ) {
        List<InformacoesCompetencia> informacoesCompetencia = gerarDatasCompetencia(dataInicial, dataFinal, primeiroPagamento);
        List<ParcelaEmprestimo> parcelas = new ArrayList<>();

        //-- 1° determinar a quantidade de parcelas
        long qtdParcelas = ChronoUnit.MONTHS.between(primeiroPagamento.withDayOfMonth(1), dataFinal.withDayOfMonth(1)) + 1;


        //-- 2° amortização fixa
        BigDecimal amortizacao = valorEmprestimo.divide(BigDecimal.valueOf(qtdParcelas), SCALE, RoundingMode.HALF_UP);

        //-- 3° taxa de juros
        BigDecimal taxaJuros = taxaJurosPercentual.divide(BigDecimal.valueOf(100), SCALE, RoundingMode.HALF_UP);

        //-- Inicia variáveis de controle
        BigDecimal saldoAnterior = valorEmprestimo;
        BigDecimal acumuladoAnterior = BigDecimal.ZERO;

        //-- 1ª linha padrão
        ParcelaEmprestimo primeira = ParcelaEmprestimo.padrao(dataInicial, valorEmprestimo);
        parcelas.add(primeira);

        //-- Loop principal
        int numParcela = 0;
        for (int i = 1; i < informacoesCompetencia.size(); i++) {
            LocalDate dataAtual = informacoesCompetencia.get(i).getData();
            LocalDate dataAnterior = informacoesCompetencia.get(i - 1).getData();
            boolean ehPagamento = informacoesCompetencia.get(i).isEhPagamento();
            long diasEntre = ChronoUnit.DAYS.between(dataAnterior, dataAtual);

            //-- Cálculo da provisão de juros
            BigDecimal dias = BigDecimal.valueOf(diasEntre);
            BigDecimal expoente = dias.divide(BASE_DIAS, SCALE, RoundingMode.HALF_UP);
            BigDecimal base = BigDecimal.ONE.add(taxaJuros);

            /*
            BigDecimal fator = BigDecimal.valueOf(
                    Math.exp(expoente.multiply(BigDecimal.valueOf(Math.log(base.doubleValue()))).doubleValue())
            );
            */

            BigDecimal fator = BigDecimal.valueOf(Math.pow(base.doubleValue(), expoente.doubleValue()));
            BigDecimal provisao = fator
                    .subtract(BigDecimal.ONE)
                    .multiply(saldoAnterior.add(acumuladoAnterior))
                    .setScale(SCALE, RoundingMode.HALF_UP);

            BigDecimal amortizacaoAtual = ehPagamento ? amortizacao : BigDecimal.ZERO;
            BigDecimal jurosPago = ehPagamento ? acumuladoAnterior.add(provisao) : BigDecimal.ZERO;
            BigDecimal acumulado = acumuladoAnterior.add(provisao).subtract(jurosPago);
            BigDecimal saldo = saldoAnterior.subtract(amortizacaoAtual);
            BigDecimal total = ehPagamento ? amortizacaoAtual.add(jurosPago) : BigDecimal.ZERO;
            BigDecimal saldoDevedor = saldo.add(acumulado);

            String consolidada = ehPagamento ? (++numParcela) + "/" + qtdParcelas : "";

            ParcelaEmprestimo parcela = new ParcelaEmprestimo(
                    dataAtual,
                    BigDecimal.ZERO,
                    saldoDevedor.setScale(2, RoundingMode.HALF_UP),
                    consolidada,
                    total.setScale(2, RoundingMode.HALF_UP),
                    amortizacaoAtual.setScale(2, RoundingMode.HALF_UP),
                    saldo.setScale(2, RoundingMode.HALF_UP),
                    provisao.setScale(2, RoundingMode.HALF_UP),
                    acumulado.setScale(2, RoundingMode.HALF_UP),
                    jurosPago.setScale(2, RoundingMode.HALF_UP)
            );

            parcelas.add(parcela);

            //-- Atualiza variáveis para o próximo loop
            saldoAnterior = saldo;
            acumuladoAnterior = acumulado;
        }

        return parcelas;
    }

    private static List<InformacoesCompetencia> gerarDatasCompetencia(LocalDate dataInicial, LocalDate dataFinal, LocalDate primeiroPagamento) {
        List<InformacoesCompetencia> informacoesCompetencia = new ArrayList<>();

        //-- A data inicial sempre estará presente
        informacoesCompetencia.add(new InformacoesCompetencia(dataInicial, false));

        //-- Fazer um loop enquanto a data de final do mês for menor que a data final
        LocalDate dataFimMesAtual = dataInicial.withDayOfMonth(dataInicial.lengthOfMonth());

        while (dataFimMesAtual.isBefore(dataFinal)) {
            LocalDate pagamentoNoMes = primeiroPagamento.withYear(dataFimMesAtual.getYear()).withMonth(dataFimMesAtual.getMonthValue());

            if (pagamentoNoMes.getDayOfMonth() > dataFimMesAtual.getDayOfMonth()) {
                pagamentoNoMes = dataFimMesAtual;
            }

            if (!pagamentoNoMes.isBefore(primeiroPagamento) ) {
                if (!pagamentoNoMes.isEqual(dataInicial)) {
                    informacoesCompetencia.add(new InformacoesCompetencia(pagamentoNoMes, true));

                    if (!pagamentoNoMes.isEqual(dataFimMesAtual)) {
                        informacoesCompetencia.add(new InformacoesCompetencia(dataFimMesAtual, false));
                    }
                }
            } else {
                if (!dataFimMesAtual.isEqual(dataInicial)) {
                    informacoesCompetencia.add(new InformacoesCompetencia(dataFimMesAtual, false));
                }
            }

            dataFimMesAtual = dataFimMesAtual.plusMonths(1);
            dataFimMesAtual = dataFimMesAtual.withDayOfMonth(dataFimMesAtual.lengthOfMonth());
        }

        //-- A data final sempre estará presente
        informacoesCompetencia.add(new InformacoesCompetencia(dataFinal, true));

        return informacoesCompetencia;
    }
}
