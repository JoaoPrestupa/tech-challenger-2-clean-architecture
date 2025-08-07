package com.fiap.tecChallenge.dtos;

import java.time.LocalTime;
import java.util.UUID;

public record UpdateRestauranteRecordDto(
        UUID id,
        String nome,
        String endereco,
        String tipoCozinha,
        LocalTime horarioFuncionamento,
        UUID usuarioId
) {
}
