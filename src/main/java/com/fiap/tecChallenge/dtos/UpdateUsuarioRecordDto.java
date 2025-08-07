package com.fiap.tecChallenge.dtos;

import com.fiap.tecChallenge.entity.TipoUsuario;

import java.util.UUID;

public record UpdateUsuarioRecordDto(
        UUID id,
        String nome,
        String email,
        String senha,
        TipoUsuario tipoUsuario
) {
}
