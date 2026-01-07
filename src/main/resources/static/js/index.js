function funcionamentoIndex(){
    var menuLateral = document.getElementById("menuLateralIndex")
    if(menuLateral.style.width === "250px"){
        menuLateral.style.width = "0";
    }else{
        menuLateral.style.width = "250px";
    }
}

function buscarCliente(){
    var textoBuscar = document.getElementById("buscarIndex").value;
    if(textoBusca === ""){
        alert("qual nome deverá ser buscado");
    }else{
        alert("buscando por: " + textoBuscar)
    }
}