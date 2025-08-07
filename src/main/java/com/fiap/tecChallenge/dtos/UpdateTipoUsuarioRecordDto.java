package com.fiap.tecChallenge.dtos;

import java.util.UUID;

public record UpdateTipoUsuarioRecordDto(
        UUID id,
        String nome
) {
}
