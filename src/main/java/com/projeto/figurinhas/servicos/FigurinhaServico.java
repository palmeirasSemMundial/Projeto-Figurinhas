package com.projeto.figurinhas.servicos;

import com.projeto.figurinhas.conversores.FigurinhaResposta;
import com.projeto.figurinhas.conversores.MinhaColecaoResposta;
import com.projeto.figurinhas.entidades.Figurinha;
import com.projeto.figurinhas.entidades.MinhaColecao;
import com.projeto.figurinhas.mapeadores.FigurinhaMapeador;
import com.projeto.figurinhas.repositorios.FigurinhaRepositorio;
import com.projeto.figurinhas.repositorios.MinhaColecaoRepositorio;


import jakarta.persistence.EntityNotFoundException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class FigurinhaServico { 
    @Autowired
    private FigurinhaRepositorio figurinhaRepositorio;

    @Autowired
    private MinhaColecaoRepositorio minhaColecaoRepositorio;


    // Catálogo.
    public List<FigurinhaResposta> listarTodasFigurinhas() {
        return figurinhaRepositorio.findAll()
            .stream()
            .map(FigurinhaMapeador::paraResposta)
            .collect(Collectors.toList());
    }


    // Minha Coleção: Lista os itens da minha coleção.
    public List<MinhaColecaoResposta> listarMinhaColecao() {
        List<MinhaColecao> colecao = minhaColecaoRepositorio.findAll();
        return colecao.stream()
            .map(item -> {
                Figurinha figurinha = figurinhaRepositorio.findById(item.getFigurinhaId())
                    .orElseThrow(() -> new EntityNotFoundException("A figurinha não foi encontrada"));
                return new MinhaColecaoResposta(
                    item.getId(),
                    item.getFigurinhaId(),
                    item.getQuantidade(),
                    figurinha.getNumero(),
                    figurinha.getNome(),
                    figurinha.getEquipe(),
                    figurinha.getTipo(),
                    figurinha.getEspecial()
                );
            })
            .collect(Collectors.toList());
    }


    @Transactional
    // Adiciona uma figurinha à minha coleção.
    public void adicionarFigurinha(Long figurinhaId) {
        figurinhaRepositorio.findById(figurinhaId)
                .orElseThrow(() -> new EntityNotFoundException("A figurinha não foi encontrada"));

        // Verifica se a figurinha já está na minha coleção, adicionando 1 unidade se sim.
        var optional = minhaColecaoRepositorio.findByFigurinhaId(figurinhaId);
        if (optional.isPresent()) {
            MinhaColecao item = optional.get();
            item.setQuantidade(item.getQuantidade() + 1);
            minhaColecaoRepositorio.save(item);
        } 
        // Caso contrário, adiciona uma nova figurinha à minha coleção.
        else {
            MinhaColecao novo = new MinhaColecao();
            novo.setFigurinhaId(figurinhaId);
            novo.setQuantidade(1);
            minhaColecaoRepositorio.save(novo);
        }
    }


    @Transactional
    public void atualizarQuantidade(Long id, Integer novaQuantidade) {
        MinhaColecao item = minhaColecaoRepositorio.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("O registro não foi encontrado"));
        // Se a quantidade for menor ou igual a 0, remove o registro.
        if (novaQuantidade <= 0) {
            minhaColecaoRepositorio.delete(item);
        }
        // Caso contrário, atualiza a quantidade.
        else {
            item.setQuantidade(novaQuantidade);
            minhaColecaoRepositorio.save(item);
        }
    }


    @Transactional
    public void removerRegistro(Long id) {
        // Verifica se o registro existe, caso contrário, lança uma exceção.
        if (!minhaColecaoRepositorio.existsById(id)) {
            throw new EntityNotFoundException("O registro não foi encontrado");
        }
        // Remove o registro.
        minhaColecaoRepositorio.deleteById(id);
    }
}



