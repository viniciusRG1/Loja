function validarForm(event){
    var idadeInput = document.getElementById("idade");
    var idade = parseInt(idadeInput.value);

    if(idade < 18){
        alert("menor de idade");
        event.preventDefault();
        return false;
    }

    var cpfInput = document.getElementById("cpf");
    var cpfLimpo = cpfInput.value.replace(/\D/g, '');

    if (cpfLimpo.length > 0 && cpfInput.Limpo.lenght !== 11){
        alert("CPF invalido");
        event.preventDefault();
        return false;
    }

    return true;
}

function mascaraCPF(input){
    let valor = input.value.replace(/\D/g, "");

    input.value = valor;
}