package com.loja.app.model;

import jakarta.persistence.*;


@Entity
@Table(name = "clientes")
public class cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String sobrenome;
    private String telefone;
    private String cpf;
    private Integer idade;
    private Double limite = 500.0;
    private Integer atrasos = 0;

    @Column(name = "debitoTotal")
    private Double debitoTotal;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public Double getLimite() { return limite; }
    public void setLimite(Double limite) { this.limite = limite; }

    public Double getDebitoTotal() { return debitoTotal; }
    public void setDebitoTotal(Double debitoTotal) { this.debitoTotal = debitoTotal; }

    public Integer getAtrasos(){
        return atrasos;
    }

    public void setAtrasos(Integer atrasos){
        this.atrasos = atrasos;
    }
    public void adicionarAtrasos(){
        if(this.atrasos == null)this.atrasos = 0;
        this.atrasos = this.atrasos + 1;
    }
    public void resetAtrasos(){
        this.atrasos = 0;
    }
}
