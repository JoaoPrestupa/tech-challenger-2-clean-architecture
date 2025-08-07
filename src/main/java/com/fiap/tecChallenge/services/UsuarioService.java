package com.fiap.tecChallenge.services;

import com.fiap.tecChallenge.dtos.SaveUsuarioRecordDto;
import com.fiap.tecChallenge.dtos.UpdateUsuarioRecordDto;
import com.fiap.tecChallenge.entity.TipoUsuario;
import com.fiap.tecChallenge.entity.Usuario;
import com.fiap.tecChallenge.repositories.TipoUsuarioRepository;
import com.fiap.tecChallenge.repositories.UsuarioRepository;
import com.fiap.tecChallenge.services.exception.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final TipoUsuarioRepository tipoUsuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, TipoUsuarioRepository tipoUsuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.tipoUsuarioRepository = tipoUsuarioRepository;
    }

    public Usuario save(SaveUsuarioRecordDto input) {
        TipoUsuario tipoUsuario = tipoUsuarioRepository.findById(input.tipoUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tipo de usuário não encontrado para o id: " + input.tipoUsuarioId()
                ));

        Usuario usuario = new Usuario();
        usuario.setNome(input.nome());
        usuario.setEmail(input.email());
        usuario.setSenha(input.senha());
        usuario.setTipoUsuario(tipoUsuario);

        return usuarioRepository.save(usuario);
    }



    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    public void update(UpdateUsuarioRecordDto input) {
        var usuario = usuarioRepository.findById(input.id()).orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado"));

        usuario.setNome(input.nome());
        usuario.setEmail(input.email());
        usuario.setSenha(input.senha());

        usuarioRepository.save(usuario);
    }

    public void delete(UUID id) {
        var usuario = usuarioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado"));
        usuarioRepository.delete(usuario);
    }

    public Usuario findById(UUID id) {
        return usuarioRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Usuario não encontrado"));
    }
}
