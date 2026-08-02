package com.example.userapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.userapi.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}