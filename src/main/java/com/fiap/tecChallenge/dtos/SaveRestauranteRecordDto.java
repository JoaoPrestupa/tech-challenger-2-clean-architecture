package com.fiap.tecChallenge.dtos;

import com.fiap.tecChallenge.entity.Usuario;

import java.time.LocalTime;
import java.util.UUID;

public record SaveRestauranteRecordDto(
        String nome,
        String endereco,
        String tipoCozinha,
        LocalTime horarioFuncionamento,
        UUID usuarioId

) {
}
