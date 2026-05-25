package br.com.matheus.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "reproducoes")
public class Reproducao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "tanque_id")
    private Tanque tanque;

    @ManyToOne
    @JoinColumn(name = "peixe_id")
    private Peixe peixe;

    @Column(name = "especie_id")
    private Integer especieId; // nullable após ALTER TABLE

    private int usuarioId;
    private Timestamp dataInicio;
    private Timestamp dataNascimento;
    private Timestamp dataReproducao;

    @Column(name = "qtdFilhotes")
    private int qtdFilhotes;

    private int quantidadeFilhotes;
    private int quantidadeSobreviventes;
    private boolean status;
    private String observacoes;

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Tanque getTanque() {
        return tanque;
    }

    public void setTanque(Tanque tanque) {
        this.tanque = tanque;
    }

    public Peixe getPeixe() {
        return peixe;
    }

    public void setPeixe(Peixe peixe) {
        this.peixe = peixe;
    }

    public Integer getEspecieId() {
        return especieId;
    }

    public void setEspecieId(Integer especieId) {
        this.especieId = especieId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Timestamp getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Timestamp t) {
        this.dataInicio = t;
    }

    public Timestamp getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Timestamp t) {
        this.dataNascimento = t;
    }

    public Timestamp getDataReproducao() {
        return dataReproducao;
    }

    public void setDataReproducao(Timestamp t) {
        this.dataReproducao = t;
    }

    public int getQtdFilhotes() {
        return qtdFilhotes;
    }

    public void setQtdFilhotes(int q) {
        this.qtdFilhotes = q;
    }

    public int getQuantidadeFilhotes() {
        return quantidadeFilhotes;
    }

    public void setQuantidadeFilhotes(int q) {
        this.quantidadeFilhotes = q;
    }

    public int getQuantidadeSobreviventes() {
        return quantidadeSobreviventes;
    }

    public void setQuantidadeSobreviventes(int q) {
        this.quantidadeSobreviventes = q;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String obs) {
        this.observacoes = obs;
    }
}