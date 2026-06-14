package com.projeto.figurinhas.conversores;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// Record para receber dados da minha coleção.
public record MinhaColecaoRequisicao(
    @NotNull(message = "O ID da figurinha é obrigatório")
    @Positive(message = "O ID da figurinha deve ser positivo")
    Long figurinhaId
) {}



