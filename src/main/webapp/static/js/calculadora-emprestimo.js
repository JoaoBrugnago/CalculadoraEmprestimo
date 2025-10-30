const form = document.querySelector(".form-calculadora-emprestimo");
const btn = form.querySelector(".btn-calculadora-emprestimo");
const inputs = form.querySelectorAll("input");

// Desabilitar botão inicialmente
btn.disabled = true;
btn.style.opacity = "0.6";
btn.style.cursor = "not-allowed";

function validarCamposPreenchidos() {
  const dataInicial = form.dataInicial.value;
  const dataFinal = form.dataFinal.value;
  const primeiroPagamento = form.primeiroPagamento.value;
  const valorEmprestimo = form.valorEmprestimo.value.trim();
  const taxaJuros = form.taxaJuros.value.trim();

  if (!dataInicial || !dataFinal || !primeiroPagamento || !valorEmprestimo || !taxaJuros) {
    return false;
  }

  return true;
}

function atualizarEstadoBotao() {
  btn.disabled = !validarCamposPreenchidos();
  btn.style.opacity = btn.disabled ? "0.6" : "1";
  btn.style.cursor = btn.disabled ? "not-allowed" : "pointer";
}

// Validar sempre que o usuário alterar algo
inputs.forEach(input => {
  input.addEventListener("input", () => {
    salvarFormulario();
    atualizarEstadoBotao();
  });
});

function salvarFormulario() {
  const dados = {};
  inputs.forEach(input => {
    dados[input.name] = input.value;
  });
  localStorage.setItem("formEmprestimo", JSON.stringify(dados));
}

function restaurarFormulario() {
  const dadosSalvos = localStorage.getItem("formEmprestimo");
  if (!dadosSalvos) return;
  const dados = JSON.parse(dadosSalvos);
  inputs.forEach(input => {
    if (dados[input.name]) {
      input.value = dados[input.name];
    }
  });
  atualizarEstadoBotao();
}

// Bloqueia envio se for inválido e dá alert específico
form.addEventListener("submit", function (e) {
  const dataInicial = form.dataInicial.value;
  const dataFinal = form.dataFinal.value;
  const primeiroPagamento = form.primeiroPagamento.value;
  const valorEmprestimo = form.valorEmprestimo.value.trim();
  const taxaJuros = form.taxaJuros.value.trim();

  const dInicial = new Date(dataInicial);
  const dFinal = new Date(dataFinal);
  const dPrimeiro = new Date(primeiroPagamento);

  if (dFinal <= dInicial) {
    e.preventDefault();
    alert("A data final deve ser maior que a data inicial.");
    return;
  }

  if (dPrimeiro <= dInicial || dPrimeiro >= dFinal) {
    e.preventDefault();
    alert("O primeiro pagamento deve estar entre a data inicial e final.");
    return;
  }

  const valorNumerico = parseNumero(valorEmprestimo);
  if (isNaN(valorNumerico) || valorNumerico <= 0) {
    e.preventDefault();
    alert("Informe um valor de empréstimo válido.");
    return;
  }

  const taxaNumerica = parseNumero(taxaJuros);
  if (isNaN(taxaNumerica) || taxaNumerica <= 0) {
    e.preventDefault();
    alert("Informe uma taxa de juros válida.");
    return;
  }
});

function parseNumero(valor) {
  let limpo = valor.replace(/[^\d,]/g, "").replace(",", ".");
  return parseFloat(limpo);
}

restaurarFormulario();
