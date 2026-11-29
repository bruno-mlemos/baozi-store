package br.com.baozi.loja.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.baozi.loja.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
