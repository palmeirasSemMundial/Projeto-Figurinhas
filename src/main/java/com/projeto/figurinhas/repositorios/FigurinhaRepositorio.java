package com.projeto.figurinhas.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projeto.figurinhas.entidades.Figurinha;


// Responsavel pela manipulação de dados das figurinhas.
public interface FigurinhaRepositorio extends JpaRepository<Figurinha, Long> {
}



