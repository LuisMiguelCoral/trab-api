package com.example.cadastro_usuario.business;

import com.example.cadastro_usuario.infrascture.entitys.Usuario;
import com.example.cadastro_usuario.infrascture.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }
    public void salvaUsuario(Usuario usuario){
        repository.saveAndFlush(usuario);
    }

    public Usuario buscaUsuarioPorEmail(String email){
        return repository.findByEmail(email).orElseThrow(

                () ->new RuntimeException("Email não encontrado")
        );

    }

    public void deletaUsuarioPorEmail(String email){
        repository.findByEmail(email);
    }


    public void atualizarUsuarioPorId(Integer id, Usuario usuario) {
        Usuario usuarioEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null ? usuario.getEmail() : usuarioEntity.getEmail())
                .nome(usuario.getNome() != null ? usuario.getNome() : usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();

        repository.saveAndFlush(usuarioAtualizado);
    }

}

