<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<c:set var="ctx" value="${pageContext.request.contextPath}" />
<fmt:setLocale value="pt_BR" />

<!DOCTYPE html>
<html lang="pt-br">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="${ctx}/static/css/calculadora-emprestimo.css">
        <title>Calculadora de Empréstimo</title>
    </head>
    <body>
        <h1>Calculadora de Empréstimo</h1>

        <form method="POST" action="${ctx}/calculadoraEmprestimo" class="form-calculadora-emprestimo">
            <div>
              <label for="dataInicial">Data Inicial</label>
              <input type="date" id="dataInicial" name="dataInicial">
            </div>
            <div>
              <label for="dataFinal">Data Final</label>
              <input type="date" id="dataFinal" name="dataFinal">
            </div>
            <div>
              <label for="primeiroPagamento">Primeiro Pagamento</label>
              <input type="date" id="primeiroPagamento" name="primeiroPagamento">
            </div>
            <div>
              <label for="valorEmprestimo">Valor do Empréstimo</label>
              <input type="text" id="valorEmprestimo" name="valorEmprestimo" placeholder="Ex: 140.000,00">
            </div>
            <div>
              <label for="taxaJuros">Taxa de Juros</label>
              <input type="text" id="taxaJuros" name="taxaJuros" placeholder="Ex: 7%">
            </div>
            <div>
              <button type="submit" class="btn-calculadora-emprestimo">Calcular</button>
            </div>
        </form>

        <c:if test="${not empty parcelas}">
            <table class="table-calculadora-emprestimo">
                <thead>
                    <tr>
                        <th colspan="3">Empréstimo</th>
                        <th colspan="2">Parcela</th>
                        <th colspan="2">Principal</th>
                        <th colspan="3">Juros</th>
                    </tr>
                    <tr>
                        <th>Data de Competência</th>
                        <th>Valor do Empréstimo</th>
                        <th>Saldo Devedor</th>
                        <th>Consolidada</th>
                        <th>Total</th>
                        <th>Amortização</th>
                        <th>Saldo</th>
                        <th>Provisão</th>
                        <th>Acumulado</th>
                        <th>Pago</th>
                    </tr>
                </thead>

                <tbody>
                    <c:forEach var="parcela" items="${parcelas}">
                        <tr>
                            <td>
                              ${parcela.dataCompetenciaFormatada}
                            </td>

                            <td>
                              <fmt:formatNumber value="${parcela.valorEmprestimo}" type="currency" currencySymbol="R$" minFractionDigits="2" />
                            </td>

                            <td>
                              <fmt:formatNumber value="${parcela.saldoDevedor}" type="currency" currencySymbol="R$" minFractionDigits="2" />
                            </td>

                            <td>${parcela.consolidada}</td>

                            <td>
                              <fmt:formatNumber value="${parcela.total}" type="currency" currencySymbol="R$" minFractionDigits="2" />
                            </td>

                            <td>
                              <fmt:formatNumber value="${parcela.amortizacao}" type="currency" currencySymbol="R$" minFractionDigits="2" />
                            </td>

                            <td>
                              <fmt:formatNumber value="${parcela.saldo}" type="currency" currencySymbol="R$" minFractionDigits="2" />
                            </td>

                            <td>
                              <fmt:formatNumber value="${parcela.provisao}" type="currency" currencySymbol="R$" minFractionDigits="2" />
                            </td>

                            <td>
                              <fmt:formatNumber value="${parcela.acumulado}" type="currency" currencySymbol="R$" minFractionDigits="2" />
                            </td>

                            <td>
                              <fmt:formatNumber value="${parcela.pago}" type="currency" currencySymbol="R$" minFractionDigits="2" />
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>

        <c:if test="${not empty error}">
            <div class="mensagem-erro">
                ${error}
            </div>
        </c:if>


    <script src="${ctx}/static/js/calculadora-emprestimo.js"></script>
    </body>
</html>