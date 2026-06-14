package com.projeto.figurinhas.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "MINHA_COLECAO")
public class MinhaColecao implements java.io.Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long figurinhaId;
    private Integer quantidade;


    public MinhaColecao() {}


    // ID: Capturar o valor automático gerado pelo banco de dados.
    public Long getId() {
        return id;
    }

    // ID: Atribuir um valor ao ID (somente em casos específicos, não em inserções).
    public void setId(Long id) {
        this.id = id; 
    }


    //Figurinha: Capturar o valor da minha figurinha.
    public Long getFigurinhaId() {
        return figurinhaId;
    }


    // Figurinha: Atribuir um valor sa minha figurinha.
    public void setFigurinhaId(Long figurinhaId) {
        this.figurinhaId = figurinhaId;
    }


    // Quantidade: Capturar o valor da quantidade da minha figurinha.
    public Integer getQuantidade() {
        return quantidade;
    }


    // Quantidade: Atribuir um valor à quantidade da minha figurinha.
    public void setQuantidade(Integer quantidade) { 
        this.quantidade = quantidade; 
    }


    // hashCode: Retorna o hash code do objeto.
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }


    // equals: Verifica se dois objetos são iguais.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        MinhaColecao other = (MinhaColecao) obj;
        if (id == null) {
            if (other.id != null) {
                return false;
            }
        }
        else if (!id.equals(other.id)) {
            return false;
        }
        return true;
    }
}


