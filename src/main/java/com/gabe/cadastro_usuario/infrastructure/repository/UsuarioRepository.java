package com.gabe.cadastro_usuario.infrastructure.repository;

import com.gabe.cadastro_usuario.infrastructure.entitys.usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<usuario, Integer> {

    Optional<usuario> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}
