package com.senai.ml.atividadesaep.models;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;


@Entity
@Table(name="movimentacao")
public class Movimentacao{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="movimentacao_id")
    private Integer movimentacaoId;

    @Column(name="data_movimentacao")
    private LocalDateTime dataMovimentacao;

    @Column(name="entrou_medicamento")
    private Boolean entrouMedicamento;

    @Column(name="responsavel")
    private String responsavel;

    public Movimentacao(Integer movimentacaoId, LocalDateTime dataMovimentacao, Boolean entrouMedicamento,
            String responsavel) {
        this.movimentacaoId = movimentacaoId;
        this.dataMovimentacao = dataMovimentacao;
        this.entrouMedicamento = entrouMedicamento;
        this.responsavel = responsavel;
    }

    public Integer getMovimentacaoId() {
        return movimentacaoId;
    }

    public void setMovimentacaoId(Integer movimentacaoId) {
        this.movimentacaoId = movimentacaoId;
    }

    public LocalDateTime getDataMovimentacao() {
        return dataMovimentacao;
    }

    public void setDataMovimentacao(LocalDateTime dataMovimentacao) {
        this.dataMovimentacao = dataMovimentacao;
    }

    public Boolean getEntrouMedicamento() {
        return entrouMedicamento;
    }

    public void setEntrouMedicamento(Boolean entrouMedicamento) {
        this.entrouMedicamento = entrouMedicamento;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    



    
}