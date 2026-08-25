package com.quickcoders.auth_auto_project_modulo_9.repository;

import com.quickcoders.auth_auto_project_modulo_9.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
