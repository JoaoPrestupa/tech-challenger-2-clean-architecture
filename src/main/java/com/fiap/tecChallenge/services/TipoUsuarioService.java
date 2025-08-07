package com.fiap.tecChallenge.services;

import com.fiap.tecChallenge.dtos.SaveTipoUsuarioRecordDto;
import com.fiap.tecChallenge.dtos.UpdateTipoUsuarioRecordDto;
import com.fiap.tecChallenge.entity.TipoUsuario;
import com.fiap.tecChallenge.repositories.TipoUsuarioRepository;
import com.fiap.tecChallenge.services.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TipoUsuarioService {

    private final TipoUsuarioRepository tipoUsuarioRepository;

    public TipoUsuarioService(TipoUsuarioRepository tipoUsuarioRepository){
        this.tipoUsuarioRepository = tipoUsuarioRepository;
    }



    public TipoUsuario save(SaveTipoUsuarioRecordDto input) {
        var tipoUsuario = new TipoUsuario();
        tipoUsuario.setNome(input.nome());
        return tipoUsuarioRepository.save(tipoUsuario);
    }

    public List<TipoUsuario> getAll() {
        return tipoUsuarioRepository.findAll();
    }

    public TipoUsuario getById(UUID id) {
        return tipoUsuarioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tipo usuario não encontrado"));
    }

    public void delete(UUID id) {
        var tipoUsuario = tipoUsuarioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tipo usuario não encontrado"));
        tipoUsuarioRepository.delete(tipoUsuario);
    }

    public void update(UpdateTipoUsuarioRecordDto input) {
        var tipoUsuario = tipoUsuarioRepository.findById(input.id()).orElseThrow(() -> new ResourceNotFoundException("Tipo usuario não encontrado"));
        tipoUsuario.setNome(input.nome());
        tipoUsuarioRepository.save(tipoUsuario);

    }



}
