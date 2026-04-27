package com.senai.ml.atividadesaep.models;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="medicamento")
public class Medicamento {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="medicamento_id")
    private Integer medicamentoId;

    @Column(name="nome")
    private String nome;

    @Column(name="dosagem")
    private String dosagem;

    @Column(name="forma_administracao")
    private String formaAdministracao;

    @Column(name="condicao_armazenamento")
    private String condicaoArmazenamento;

    @Column(name="validade")
    private LocalDate validade;

    @Column(name="lote")
    private String lote;

    public Medicamento(Integer medicamentoId, String nome, String dosagem, String formaAdministracao,
            String condicaoArmazenamento, LocalDate validade, String lote) {
        this.medicamentoId = medicamentoId;
        this.nome = nome;
        this.dosagem = dosagem;
        this.formaAdministracao = formaAdministracao;
        this.condicaoArmazenamento = condicaoArmazenamento;
        this.validade = validade;
        this.lote = lote;
    }

    public Integer getMedicamentoId() {
        return medicamentoId;
    }

    public void setMedicamentoId(Integer medicamentoId) {
        this.medicamentoId = medicamentoId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDosagem() {
        return dosagem;
    }

    public void setDosagem(String dosagem) {
        this.dosagem = dosagem;
    }

    public String getFormaAdministracao() {
        return formaAdministracao;
    }

    public void setFormaAdministracao(String formaAdministracao) {
        this.formaAdministracao = formaAdministracao;
    }

    public String getCondicaoArmazenamento() {
        return condicaoArmazenamento;
    }

    public void setCondicaoArmazenamento(String condicaoArmazenamento) {
        this.condicaoArmazenamento = condicaoArmazenamento;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    

    
}
