package br.com.matheus.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "parametros_agua")
public class ParametroAgua {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "tanque_id")
    private Tanque tanque;

    private Timestamp dataHora;
    private double temperatura;
    private double ph;
    private double amonia;
    private double oxigenio;
    private double nitrito;
    private String observacoes;

    // Método para verificar se algum parâmetro está fora do ideal
    public boolean estaForaDoIdeal() {
        // Exemplo simples de validação
        if (temperatura < 20 || temperatura > 28)
            return true;
        if (ph < 6.5 || ph > 7.5)
            return true;
        if (amonia > 0.5)
            return true;
        if (nitrito > 0.3)
            return true;
        return false;
    }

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

    public Timestamp getDataHora() {
        return dataHora;
    }

    public void setDataHora(Timestamp dataHora) {
        this.dataHora = dataHora;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getPh() {
        return ph;
    }

    public void setPh(double ph) {
        this.ph = ph;
    }

    public double getAmonia() {
        return amonia;
    }

    public void setAmonia(double amonia) {
        this.amonia = amonia;
    }

    public double getOxigenio() {
        return oxigenio;
    }

    public void setOxigenio(double oxigenio) {
        this.oxigenio = oxigenio;
    }

    public double getNitrito() {
        return nitrito;
    }

    public void setNitrito(double nitrito) {
        this.nitrito = nitrito;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    @Override
    public String toString() {
        return "ParametroAgua [id=" + id + ", tanque=" + tanque.getDescricao() + ", temperatura=" + temperatura + "]";
    }
}
