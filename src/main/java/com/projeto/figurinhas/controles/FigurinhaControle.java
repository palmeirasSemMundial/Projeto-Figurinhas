package com.projeto.figurinhas.controles;

import com.projeto.figurinhas.conversores.FigurinhaResposta;
import com.projeto.figurinhas.conversores.MinhaColecaoRequisicao;
import com.projeto.figurinhas.conversores.MinhaColecaoResposta;
import com.projeto.figurinhas.servicos.FigurinhaServico;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/figurinhas")
// Conexão com o front-end.
@CrossOrigin(origins = "http://localhost:4200")
public class FigurinhaControle {


    @Autowired
    private FigurinhaServico servico;


    // GET: Lista todas as figurinhas disponíveis.
    @GetMapping("/catalogo")
    public ResponseEntity<List<FigurinhaResposta>> listarCatalogo() {
        return ResponseEntity.ok(servico.listarTodasFigurinhas());
    }


    // GET: Lista todas as figurinhas da minha coleção.
    @GetMapping("/minha-colecao")
    public ResponseEntity<List<MinhaColecaoResposta>> listarMinhaColecao() {
        return ResponseEntity.ok(servico.listarMinhaColecao());
    }


    // POST: Adiciona uma figurinha à minha coleção.
    @PostMapping("/minha-colecao")
    public ResponseEntity<Void> adicionar(@Valid @RequestBody MinhaColecaoRequisicao requisicao) {
        servico.adicionarFigurinha(requisicao.figurinhaId());
        return ResponseEntity.noContent().build();
    }


    // PUT: Atualiza a quantidade de uma figurinha na minha coleção.
    @PutMapping("/minha-colecao/{id}")
    public ResponseEntity<Void> atualizarQuantidade(@PathVariable Long id,
                                                     @RequestParam Integer quantidade) {
        servico.atualizarQuantidade(id, quantidade);
        return ResponseEntity.noContent().build();
    }


    // DELETE: Remove uma figurinha da minha coleção.
    @DeleteMapping("/minha-colecao/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        servico.removerRegistro(id);
        return ResponseEntity.noContent().build(); 
    }
}



