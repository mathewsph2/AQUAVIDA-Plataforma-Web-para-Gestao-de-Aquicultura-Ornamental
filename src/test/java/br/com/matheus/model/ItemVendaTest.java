package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ItemVendaTest {

    @Test
    void deveCalcularSubtotalCorretamente() {
        ItemVenda item = new ItemVenda();
        item.setQuantidade(5);
        item.setValorUnitario(10.0);
        assertEquals(50.0, item.calcSubtotal());
    }

    @Test
    void deveRetornarIdCorreto() {
        ItemVenda item = new ItemVenda();
        item.setId(1);
        assertEquals(1, item.getId());
    }

    @Test
    void deveRetornarVendaCorreta() {
        Venda v = new Venda();
        v.setId(10);
        ItemVenda item = new ItemVenda();
        item.setVenda(v);
        assertEquals(10, item.getVenda().getId());
    }

    @Test
    void deveRetornarPeixeCorreto() {
        Peixe p = new Peixe();
        p.setNome("Tilápia");
        ItemVenda item = new ItemVenda();
        item.setPeixe(p);
        assertEquals("Tilápia", item.getPeixe().getNome());
    }

    @Test
    void deveRetornarTanqueCorreto() {
        Tanque t = new Tanque();
        t.setNome("Tanque A");
        ItemVenda item = new ItemVenda();
        item.setTanque(t);
        assertEquals("Tanque A", item.getTanque().getNome());
    }

    @Test
    void deveRetornarQuantidadeCorreta() {
        ItemVenda item = new ItemVenda();
        item.setQuantidade(7);
        assertEquals(7, item.getQuantidade());
    }

    @Test
    void deveRetornarValorUnitarioCorreto() {
        ItemVenda item = new ItemVenda();
        item.setValorUnitario(12.5);
        assertEquals(12.5, item.getValorUnitario());
    }

    @Test
    void deveRetornarSubtotalCorreto() {
        ItemVenda item = new ItemVenda();
        item.setSubtotal(99.9);
        assertEquals(99.9, item.getSubtotal());
    }

    @Test
    void deveRetornarToStringCorreto() {
        Peixe p = new Peixe();
        p.setNome("Tilápia");
        Tanque t = new Tanque();
        t.setNome("Tanque A");

        ItemVenda item = new ItemVenda();
        item.setId(1);
        item.setPeixe(p);
        item.setTanque(t);
        item.setQuantidade(3);
        item.setSubtotal(30.0);

        String esperado = "ItemVenda [id=1, peixe=Tilápia, tanque=Tanque A, quantidade=3, subtotal=30.0]";
        assertEquals(esperado, item.toString());
    }
}
