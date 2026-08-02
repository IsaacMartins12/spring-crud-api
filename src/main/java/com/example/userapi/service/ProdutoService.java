package com.example.userapi.service;

import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.example.userapi.exceptions.RecursoNaoEncontradoException;
import com.example.userapi.model.Produto;
import com.example.userapi.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(@NonNull Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto com ID "+id+" não encontrado."));
    }

    public Produto salvarProduto(@NonNull Produto produto) {
        return produtoRepository.save(produto);
    }

    public void deletarProduto(@NonNull Long id) {

        if (!produtoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Produto com ID "+id +" não encontrado.");
        }
        produtoRepository.deleteById(id);
    }
    
}