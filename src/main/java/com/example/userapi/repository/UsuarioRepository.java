package com.example.userapi.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.userapi.model.Usuario;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);

}
