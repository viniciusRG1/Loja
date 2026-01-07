package com.loja.app.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import java.util.List;

import com.loja.app.model.cliente;
import com.loja.app.model.Compra;
import com.loja.app.model.itemCompra;
import com.loja.app.repository.clienteRepository;
import com.loja.app.repository.compraRepository;


@Controller
public class ControleVendas {
    @Autowired private clienteRepository repoCliente;
    @Autowired private compraRepository repoCompra;

    @GetMapping("/vendas/nova/{id}")
    public String teleNovaVenda(@PathVariable Integer id, Model model) {
        cliente cl = repoCliente.findById(id).orElse(null);
        model.addAttribute("cliente", cl);
        return "nova-venda";
    }

    @PostMapping("/vendas/salvar")
    @ResponseBody
    public String salvarVenda(@RequestBody DadosVendaDTO dados){
        cliente cl = repoCliente.findById(dados.clienteId).get();
        Compra novaCompra = new Compra();
        novaCompra.setCliente(cl);
        novaCompra.setValorTotal(dados.total);

        for (itemDTO itemTemp: dados.itens){
            itemCompra itemReal = new itemCompra();
            itemReal.setNome(itemTemp.nome);
            itemReal.setValor(itemTemp.valor);
            itemReal.setDescricao(itemTemp.descricao);
            itemReal.setCompra(novaCompra);
        }
            if(cl.getDebitoTotal()==null) cl.setDebitoTotal(0.0);
            cl.setDebitoTotal(cl.getDebitoTotal() + dados.total);
            repoCompra.save(novaCompra);
            repoCliente.save(cl);
            return "sucesso";
        
    }
    static class DadosVendaDTO {
        public Integer clienteId;
        public Double total;
        public List<itemDTO> itens;
    }
    static class itemDTO {
        public String nome;
        public Double valor;
        public String descricao;
    }
    
}
