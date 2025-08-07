package com.fiap.tecChallenge.dtos;

import java.util.UUID;

public record UpdateItemCardapioRecordDto(
        UUID id,
        String nome,
        String descricao,
        Double preco,
        boolean disponivelSomenteNoLocal,
        String fotoCaminho,
        UUID restauranteId
) {
}
