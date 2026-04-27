package com.senai.ml.atividadesaep.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table (name="estoque")
public class Estoque {
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="estoque_id")
    private Integer estoqueId;

    @Column(name="qtd_estoque_medicamento")
    private Integer qtdEstoqueMedicamento;

    public Estoque(Integer estoqueId, Integer qtdEstoqueMedicamento) {
        this.estoqueId = estoqueId;
        this.qtdEstoqueMedicamento = qtdEstoqueMedicamento;
    }

    public Integer getEstoqueId() {
        return estoqueId;
    }

    public void setEstoqueId(Integer estoqueId) {
        this.estoqueId = estoqueId;
    }

    public Integer getQtdEstoqueMedicamento() {
        return qtdEstoqueMedicamento;
    }

    public void setQtdEstoqueMedicamento(Integer qtdEstoqueMedicamento) {
        this.qtdEstoqueMedicamento = qtdEstoqueMedicamento;
    }

    

    
}
