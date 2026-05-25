package br.com.matheus.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "fornecedores")
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 20, unique = true)
    private String cnpjCpf;

    @Column(length = 100)
    private String email;

    @Column(length = 20)
    private String telefone;

    @Column(length = 200)
    private String endereco;



    // Relacionamento: um fornecedor pode fornecer vários peixes
    @OneToMany(mappedBy = "fornecedor", cascade = CascadeType.ALL)
    private List<Peixe> peixes;


    
    // Relacionamento: um fornecedor pode ter várias compras
    @OneToMany(mappedBy = "fornecedor", cascade = CascadeType.ALL)
    private List<Compra> compras;


    
    // Getters e Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpjCpf() {
        return cnpjCpf;
    }

    public void setCnpjCpf(String cnpjCpf) {
        this.cnpjCpf = cnpjCpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public List<Compra> getCompras() {
        return compras;
    }

    public void setCompras(List<Compra> compras) {
        this.compras = compras;
    }



    public List<Peixe> getPeixes() {
    return peixes;
    }

    public void setPeixes(List<Peixe> peixes) {
    this.peixes = peixes;
    }


}
