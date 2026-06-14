package com.projeto.figurinhas.conversores;


// Record para retornar dados da minha coleção.
public record MinhaColecaoResposta(
    Long id,
    Long figurinhaId,
    Integer quantidade,
    Integer numero,
    String nome,
    String equipe,
    String tipo,
    Boolean especial
) {}
