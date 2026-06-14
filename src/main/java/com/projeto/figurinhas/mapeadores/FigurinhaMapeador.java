package com.projeto.figurinhas.mapeadores;

import com.projeto.figurinhas.conversores.FigurinhaRequisicao;
import com.projeto.figurinhas.conversores.FigurinhaResposta;
import com.projeto.figurinhas.entidades.Figurinha;


// Classe para mapear entre entidades e requisições/respostas.
public class FigurinhaMapeador {

    public static Figurinha paraEntidade(FigurinhaRequisicao requisicao) {
        Figurinha figurinha = new Figurinha();
        figurinha.setNumero(requisicao.numero());
        figurinha.setNome(requisicao.nome());
        figurinha.setEquipe(requisicao.equipe());
        figurinha.setTipo(requisicao.tipo());
        figurinha.setEspecial(requisicao.especial() != null ? requisicao.especial() : false);
        return figurinha;
    }


    public static FigurinhaResposta paraResposta(Figurinha figurinha) {
        return new FigurinhaResposta(
            figurinha.getId(),
            figurinha.getNumero(),
            figurinha.getNome(),
            figurinha.getEquipe(),
            figurinha.getTipo(),
            figurinha.getEspecial()
        );
    }
}



