package com.example.userapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.userapi.exceptions.RecursoNaoEncontradoException;
import com.example.userapi.model.Produto;
import com.example.userapi.repository.ProdutoRepository;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    @Test
    void listarProdutosRetornaTodosOsProdutos() {
        List<Produto> produtos = List.of(
                new Produto("Teclado", 199.90),
                new Produto("Mouse", 99.50)
        );
        when(produtoRepository.findAll()).thenReturn(produtos);

        List<Produto> resultado = produtoService.listarProdutos();

        assertEquals(2, resultado.size());
        assertEquals("Teclado", resultado.get(0).getNome());
        verify(produtoRepository).findAll();
    }

    @Test
    void buscarPorIdRetornaProdutoQuandoEncontrado() {
        Produto produto = new Produto("Monitor", 1200.0);
        when(produtoRepository.findById(1L)).thenReturn(Optional.of(produto));

        Produto resultado = produtoService.buscarPorId(1L);

        assertEquals("Monitor", resultado.getNome());
        assertEquals(1200.0, resultado.getPreco());
    }

    @Test
    void buscarPorIdLancaExcecaoQuandoNaoEncontrado() {
        when(produtoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> produtoService.buscarPorId(99L));
    }

    @Test
    void salvarProdutoPersisteViaRepository() {
        Produto produto = new Produto("Headset", 350.0);
        when(produtoRepository.save(produto)).thenReturn(produto);

        Produto salvo = produtoService.salvarProduto(produto);

        assertEquals("Headset", salvo.getNome());
        verify(produtoRepository).save(produto);
    }

    @Test
    void deletarProdutoRemoveQuandoExiste() {
        when(produtoRepository.existsById(1L)).thenReturn(true);

        produtoService.deletarProduto(1L);

        verify(produtoRepository).deleteById(1L);
    }

    @Test
    void deletarProdutoLancaExcecaoQuandoNaoExiste() {
        when(produtoRepository.existsById(42L)).thenReturn(false);

        assertThrows(RecursoNaoEncontradoException.class, () -> produtoService.deletarProduto(42L));
    }
}
