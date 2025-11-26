package com.gabe.cadastro_usuario.controller;

import com.gabe.cadastro_usuario.business.UsuarioService;
import com.gabe.cadastro_usuario.infrastructure.entitys.usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor

public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody usuario Usuario){
        usuarioService.salvarUsuario(Usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<usuario> buscarUsuarioPorEmail(@RequestParam String email){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email){
        usuarioService.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarusuarioPorId(@RequestParam Integer id, @RequestBody usuario Usuario) {
        usuarioService.atualizarUsuarioPorId(id, Usuario);
        return ResponseEntity.ok().build();
    }

}
