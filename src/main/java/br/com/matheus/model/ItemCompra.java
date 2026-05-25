package br.com.matheus.model;

import jakarta.persistence.*;

@Entity
@Table(name = "itens_compra")
public class ItemCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Relacionamento: cada item pertence a uma compra
    @ManyToOne
    @JoinColumn(name = "compra_id")
    private Compra compra;

    // Relacionamento: cada item refere-se a um peixe ou produto
    @ManyToOne
    @JoinColumn(name = "peixe_id")
    private Peixe peixe;


    //Novo relacionamento: tanque onde o lote foi colocado
    @ManyToOne
    @JoinColumn(name = "tanque_id", nullable = false)
    private Tanque tanque;


    private int quantidade;
    private double valorUnitario;
    private double subtotal;

    // Método para calcular subtotal
    public double calcSubtotal() {
        this.subtotal = quantidade * valorUnitario;
        return subtotal;
    }


     // Getters e Setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Compra getCompra() {
        return compra;
    }

    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public Peixe getPeixe() {
        return peixe;
    }

    public void setPeixe(Peixe peixe) {
        this.peixe = peixe;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }


    public Tanque getTanque() {
        return tanque;
    }


    public void setTanque(Tanque tanque) {
        this.tanque = tanque;
    }


}
