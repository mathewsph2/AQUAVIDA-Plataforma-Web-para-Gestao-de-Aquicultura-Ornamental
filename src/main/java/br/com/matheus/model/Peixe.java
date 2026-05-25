package br.com.matheus.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "peixes")
public class Peixe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    @Column(nullable = false, length = 50)
    private String especie;

    @Column(nullable = false, length = 30)
    private String porte;

    @Column(length = 255)
    private String comportamento;



    // Relacionamento: um peixe pode aparecer em vários itens de venda
    @OneToMany(mappedBy = "peixe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemVenda> itensVenda;

    // Relacionamento: cada peixe tem um fornecedor
    @ManyToOne
    @JoinColumn(name = "fornecedor_id")
    private Fornecedor fornecedor;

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

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public String getComportamento() {
        return comportamento;
    }

    public void setComportamento(String comportamento) {
        this.comportamento = comportamento;
    }

    public List<ItemVenda> getItensVenda() {
        return itensVenda;
    }

    public void setItensVenda(List<ItemVenda> itensVenda) {
        this.itensVenda = itensVenda;
    }

    @Override
    public String toString() {
        return "Peixe [id=" + id + ", nome=" + nome + ", especie=" + especie +
                ", porte=" + porte + ", comportamento=" + comportamento + "]";
    }

}
