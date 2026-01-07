package com.loja.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.ui.Model;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.loja.app.model.cliente;
import com.loja.app.repository.clienteRepository;


@Controller
public class controleTelaCliente {
    @Autowired
    private clienteRepository repositorio;

    @GetMapping("/clientes")
    public String listarClientes(Model model, @RequestParam(defaultValue = "0") int page, @RequestParam(required = false) String busca) {
        Page<cliente> paginaClientes;
        if(busca != null && !busca.isEmpty()){
            paginaClientes = repositorio.findByNomeContainingIgnoreCase(busca, PageRequest.of(page,10));
            model.addAttribute("busca", busca);
        }else{
            paginaClientes = repositorio.findAll(PageRequest.of(page, 10));
            model.addAttribute("busca", "");
        }
        model.addAttribute("listaClientes", paginaClientes.getContent());
        model.addAttribute("paginaAtual", page);
        model.addAttribute("temProxima", paginaClientes.hasNext());

        return "clientes";

    }

    @GetMapping("/clientes/novo")
    public String novoCliente(Model model) {
        model.addAttribute("cliente", new cliente());
        return "cadastroCliente";
    }

    @PostMapping("/clientes/salvar")
    public String salvarCliente(cliente cli) {
        repositorio.save(cli);
        return "redirect:/clientes";
    }
    
    
    
}
