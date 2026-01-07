package com.loja.app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
public class Compra {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dataCompra = LocalDateTime.now();
    private Double valorTotal;
    @ManyToOne
    @JoinColumn(name = "clienteId")
    private cliente cliente;
    @OneToMany(mappedBy = "compra", cascade=CascadeType.ALL)
    private List<itemCompra> itens = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getDataCompra() { return dataCompra; }
    public void setDataCompra(LocalDateTime dataCompra) { this.dataCompra = dataCompra; }
    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }
    public cliente getCliente() { return cliente; }
    public void setCliente(cliente cliente) { this.cliente = cliente; }
    public List<itemCompra> getItens() { return itens; }
    public void setItens(List<itemCompra> itens) { this.itens = itens; }
}
