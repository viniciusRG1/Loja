package com.loja.app.repository;

import com.loja.app.model.cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface clienteRepository extends JpaRepository<cliente, Integer>{
    Page<cliente> findByNomeContainingIgnoreCase(String nome, Pageable pageable);
}
