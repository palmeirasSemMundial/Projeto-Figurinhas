package com.projeto.figurinhas.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projeto.figurinhas.entidades.MinhaColecao;
import java.util.Optional;


// Responsavel pela manipulação de dados da minha coleção.
public interface MinhaColecaoRepositorio extends JpaRepository<MinhaColecao, Long> {
    Optional<MinhaColecao> findByFigurinhaId(Long figurinhaId);
}



