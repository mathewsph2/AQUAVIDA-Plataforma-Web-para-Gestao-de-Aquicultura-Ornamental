package br.com.matheus.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "newsletter")
public class Newsletter {

    @Id
    @Column(nullable = false, length = 100)
    private String email;

    private Timestamp dataHoraCadastro;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Timestamp getDataHoraCadastro() {
        return dataHoraCadastro;
    }

    public void setDataHoraCadastro(Timestamp t) {
        this.dataHoraCadastro = t;
    }
}