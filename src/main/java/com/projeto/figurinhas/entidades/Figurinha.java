package com.projeto.figurinhas.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "FIGURINHAS")
public class Figurinha implements java.io.Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer numero;
    private String nome;
    private String equipe;
    private String tipo;
    private Boolean especial;


    public Figurinha() {}


    // ID: Capturar o valor automático gerado pelo banco de dados.
    public Long getId() {
        return id; 
    }


    // ID: Atribuir um valor ao ID (somente em casos específicos, não em inserções).
    public void setId(Long id) {
        this.id = id; 
    }


    // Número: Capturar o valor do número da figurinha.
    public Integer getNumero() { 
        return numero; 
    }


    // Número: Atribuir um valor ao número da figurinha.
    public void setNumero(Integer numero) { 
        this.numero = numero; 
    }


    // Nome: Capturar o valor do nome da figurinha.
    public String getNome() { 
        return nome; 
    }


    // Nome: Atribuir um valor ao nome da figurinha.
    public void setNome(String nome) { 
        this.nome = nome; 
    }


    // Equipe: Capturar o valor da equipe da figurinha.
    public String getEquipe() { 
        return equipe; 
    }


    // Equipe: Atribuir um valor à equipe da figurinha.
    public void setEquipe(String equipe) { 
        this.equipe = equipe; 
    }


    // Tipo: Capturar o valor do tipo da figurinha.
    public String getTipo() { 
        return tipo; 
    }


    // Tipo: Atribuir um valor ao tipo da figurinha.
    public void setTipo(String tipo) { 
        this.tipo = tipo; 
    }


    // Especial: Capturar o valor especial da figurinha.
    public Boolean getEspecial() { 
        return especial; 
    }


    // Especial: Atribuir um valor especial à figurinha.
    public void setEspecial(Boolean especial) { 
        this.especial = especial; 
    }


    // hashCode: Retorna o hash code do objeto.
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }


    //equals: Verifica se dois objetos são iguais.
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
        Figurinha other = (Figurinha) obj;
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

