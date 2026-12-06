package com.example.userapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.userapi.model.Usuario;
import com.example.userapi.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        usuarioService = new UsuarioService(usuarioRepository);
    }

    @Test
    void registrarUsuarioCriptografaSenhaComBCrypt() {
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Usuario salvo = usuarioService.registrarUsuario("isaac", "senha-segura-123");

        assertEquals("isaac", salvo.getUsername());
        assertNotEquals("senha-segura-123", salvo.getPassword());
        assertTrue(usuarioService.verificarSenha("senha-segura-123", salvo.getPassword()));
        assertFalse(usuarioService.verificarSenha("senha-errada", salvo.getPassword()));
    }

    @Test
    void verificarSenhaRetornaFalseParaValoresNulos() {
        assertFalse(usuarioService.verificarSenha(null, "hash"));
        assertFalse(usuarioService.verificarSenha("senha", null));
    }
}
