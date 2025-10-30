package com.joaobrugnago.calculadoraemprestimo.controller;

import com.joaobrugnago.calculadoraemprestimo.model.ParcelaEmprestimo;
import com.joaobrugnago.calculadoraemprestimo.service.CalculadoraEmprestimoService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/calculadoraEmprestimo")
public class CalculadoraEmprestimoController extends HttpServlet {

    private static final String JSP_PATH = "/WEB-INF/jsp/calculadora-emprestimo.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("parcelas", new ArrayList<ParcelaEmprestimo>());
        request.setAttribute("error", null);

        RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String dataInicialStr = request.getParameter("dataInicial");
            String dataFinalStr = request.getParameter("dataFinal");
            String primeiroPagamentoStr = request.getParameter("primeiroPagamento");
            String valorEmprestimoStr = request.getParameter("valorEmprestimo");
            String taxaJurosStr = request.getParameter("taxaJuros");

            LocalDate dataInicial = LocalDate.parse(dataInicialStr);
            LocalDate dataFinal = LocalDate.parse(dataFinalStr);
            LocalDate primeiroPagamento = LocalDate.parse(primeiroPagamentoStr);
            BigDecimal valorEmprestimo = parseBigDecimal(valorEmprestimoStr);
            BigDecimal taxaJuros = parseBigDecimal(taxaJurosStr);

            List<ParcelaEmprestimo> parcelas = CalculadoraEmprestimoService.calcularEmprestimo(dataInicial, dataFinal, primeiroPagamento, valorEmprestimo, taxaJuros);
            request.setAttribute("parcelas", parcelas);

            RequestDispatcher dispatcher = request.getRequestDispatcher(JSP_PATH);
            dispatcher.forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Erro ao processar cálculo: " + e.getMessage());
            request.getRequestDispatcher(JSP_PATH).forward(request, response);
        }
    }

    private BigDecimal parseBigDecimal(String valor) {
        if (valor == null || valor.isEmpty()) return BigDecimal.ZERO;
        try {
            valor = valor.replaceAll("[^0-9,.-]", "");
            valor = valor.replace(".", "").replace(",", ".");
            return new BigDecimal(valor);
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }
}
