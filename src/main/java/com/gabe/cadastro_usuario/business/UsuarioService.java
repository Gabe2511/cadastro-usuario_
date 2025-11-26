package com.gabe.cadastro_usuario.business;

import com.gabe.cadastro_usuario.infrastructure.entitys.usuario;
import com.gabe.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void salvarUsuario(usuario Usuario){
        repository.saveAndFlush(Usuario);
    }

    public usuario buscarUsuarioPorEmail(String email) {

        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    public void deletarUsuarioPorEmail(String email){
        repository.deleteByEmail(email);
    }

    public void atualizarUsuarioPorId(Integer Id, usuario Usuario){
        usuario UsuarioEntity = repository.findById(Id).orElseThrow(()->
                new RuntimeException("usuário não encontrado"));
        usuario UsuarioAtualizado = usuario.builder()
                .email(Usuario.getEmail() != null ? Usuario.getEmail() :
                        UsuarioEntity.getEmail())
                .nome(Usuario.getNome() != null ? Usuario.getNome() :
                        UsuarioEntity.getNome())
                .id(UsuarioEntity.getId())
                .build();

        repository.saveAndFlush(UsuarioAtualizado);
    }
}
