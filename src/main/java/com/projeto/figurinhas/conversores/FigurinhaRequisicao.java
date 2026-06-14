package com.projeto.figurinhas.conversores;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


// Record para receber dados de figurinhas.
public record FigurinhaRequisicao(
    @NotNull(message = "O número da figurinha é obrigatório")
    @Positive(message = "O número da figurinha deve ser positivo")
    Integer numero,

    @NotBlank(message = "O nome da figurinha é obrigatório")
    String nome,

    String equipe,
    String tipo,
    Boolean especial
) {}