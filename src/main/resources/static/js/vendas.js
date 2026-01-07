let sacola = [];
let totalGeral = 0;

function adicionarNaSacola() {
    let nome = document.getElementById("itemNome").value;
    let valor = parseFloat(document.getElementById("itemValor").value);
    let desc = document.getElementById("itemDesc").value;

    if (!nome || isNaN(valor)) {
        alert("Preencha pelo menos Nome e Valor!");
        return;
    }

    let item = { nome: nome, valor: valor, descricao: desc };
    sacola.push(item);

    atualizarTabela();
    document.getElementById("itemNome").value = "";
    document.getElementById("itemValor").value = "";
    document.getElementById("itemDesc").value = "";
    document.getElementById("itemNome").focus();
}

function atualizarTabela() {
    let tbody = document.getElementById("listaItens");
    tbody.innerHTML = "";
    totalGeral = 0;

    sacola.forEach((item, index) => {
        totalGeral += item.valor;
        
        let linha = `<tr>
            <td>${item.nome}</td>
            <td>${item.descricao}</td>
            <td>R$ ${item.valor.toFixed(2)}</td>
            <td><button onclick="removerItem(${index})" style="color:red; cursor:pointer;">X</button></td>
        </tr>`;
        tbody.innerHTML += linha;
    });

    document.getElementById("valorTotalDisplay").innerText = totalGeral.toFixed(2);
}

function removerItem(index) {
    sacola.splice(index, 1);
    atualizarTabela();
}

function finalizarCompra() {
    if (sacola.length === 0) {
        alert("A sacola está vazia!");
        return;
    }

    let idCliente = document.getElementById("idCliente").value;

    let pacoteDeDados = {
        clienteId: parseInt(idCliente),
        total: totalGeral,
        itens: sacola
    };

    fetch("/vendas/salvar", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(pacoteDeDados)
    })
    .then(resposta => resposta.text())
    .then(texto => {
        if(texto === "sucesso") {
            alert("Venda Realizada com Sucesso!");
            window.location.href = "/clientes";
        } else {
            alert("Erro ao salvar.");
        }
    })
    .catch(erro => console.error("Erro:", erro));
}