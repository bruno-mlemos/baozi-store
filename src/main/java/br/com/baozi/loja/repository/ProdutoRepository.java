package br.com.baozi.loja.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.baozi.loja.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
