package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ItemCompraTest {

    @Test
    void deveCalcularSubtotalCorretamente() {
        ItemCompra item = new ItemCompra();
        item.setQuantidade(4);
        item.setValorUnitario(15.0);
        assertEquals(60.0, item.calcSubtotal());
    }

    @Test
    void deveRetornarIdCorreto() {
        ItemCompra item = new ItemCompra();
        item.setId(1);
        assertEquals(1, item.getId());
    }

    @Test
    void deveRetornarCompraCorreta() {
        Compra c = new Compra();
        c.setId(10);
        ItemCompra item = new ItemCompra();
        item.setCompra(c);
        assertEquals(10, item.getCompra().getId());
    }

    @Test
    void deveRetornarPeixeCorreto() {
        Peixe p = new Peixe();
        p.setNome("Carpa");
        ItemCompra item = new ItemCompra();
        item.setPeixe(p);
        assertEquals("Carpa", item.getPeixe().getNome());
    }

    @Test
    void deveRetornarTanqueCorreto() {
        Tanque t = new Tanque();
        t.setNome("Tanque B");
        ItemCompra item = new ItemCompra();
        item.setTanque(t);
        assertEquals("Tanque B", item.getTanque().getNome());
    }

    @Test
    void deveRetornarQuantidadeCorreta() {
        ItemCompra item = new ItemCompra();
        item.setQuantidade(8);
        assertEquals(8, item.getQuantidade());
    }

    @Test
    void deveRetornarValorUnitarioCorreto() {
        ItemCompra item = new ItemCompra();
        item.setValorUnitario(20.0);
        assertEquals(20.0, item.getValorUnitario());
    }

    @Test
    void deveRetornarSubtotalCorreto() {
        ItemCompra item = new ItemCompra();
        item.setSubtotal(99.9);
        assertEquals(99.9, item.getSubtotal());
    }
}
