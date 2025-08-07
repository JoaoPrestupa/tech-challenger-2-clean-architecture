package com.fiap.tecChallenge.dtos;

import com.fiap.tecChallenge.entity.TipoUsuario;

import java.util.UUID;

public record SaveUsuarioRecordDto(
        String nome,
        String email,
        String senha,
        UUID tipoUsuarioId
) {
}
