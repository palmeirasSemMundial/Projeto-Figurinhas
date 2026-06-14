package com.projeto.figurinhas.conversores;

// Record para retornar dados das figurinhas.
public record FigurinhaResposta(
    Long id,
    Integer numero,
    String nome,
    String equipe,
    String tipo,
    Boolean especial
) {}



