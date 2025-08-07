package com.fiap.tecChallenge.dtos;

import java.util.UUID;

public record SaveItemCardapioRecordDto(
        String nome,
        String descricao,
        Double preco,
        boolean disponivelSomenteNoLocal,
        String fotoCaminho,
        UUID restauranteId
) {
}
