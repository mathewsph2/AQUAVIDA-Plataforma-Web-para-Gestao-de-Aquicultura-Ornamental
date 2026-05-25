package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.sql.Timestamp;
import java.util.List;
import java.util.ArrayList;

class CompraTest {

    @Test
    void deveCalcularTotalCorretamente() {
        Compra c = new Compra();
        c.setValorTotal(250.50);
        assertEquals(250.50, c.calcularTotal());
    }

    @Test
    void deveRetornarIdCorreto() {
        Compra c = new Compra();
        c.setId(10);
        assertEquals(10, c.getId());
    }

    @Test
    void deveRetornarFornecedorCorreto() {
        Fornecedor f = new Fornecedor();
        f.setNome("Fornecedor X");
        Compra c = new Compra();
        c.setFornecedor(f);
        assertEquals("Fornecedor X", c.getFornecedor().getNome());
    }

    @Test
    void deveRetornarUsuarioIdCorreto() {
        Compra c = new Compra();
        c.setUsuarioId(123);
        assertEquals(123, c.getUsuarioId());
    }

    @Test
    void deveRetornarDataCompraCorreta() {
        Timestamp ts = Timestamp.valueOf("2026-05-21 12:31:00");
        Compra c = new Compra();
        c.setDataCompra(ts);
        assertEquals(ts, c.getDataCompra());
    }

    @Test
    void deveRetornarValorTotalCorreto() {
        Compra c = new Compra();
        c.setValorTotal(300.0);
        assertEquals(300.0, c.getValorTotal());
    }

    @Test
    void deveRetornarFormaPagtoCorreta() {
        Compra c = new Compra();
        c.setFormaPagto("Boleto");
        assertEquals("Boleto", c.getFormaPagto());
    }

    @Test
    void deveRetornarObservacoesCorretas() {
        Compra c = new Compra();
        c.setObservacoes("Compra teste");
        assertEquals("Compra teste", c.getObservacoes());
    }

    @Test
    void deveRetornarItensCompraCorretos() {
        Compra c = new Compra();
        List<ItemCompra> itens = new ArrayList<>();
        ItemCompra item = new ItemCompra();
        itens.add(item);
        c.setItensCompra(itens);
        assertEquals(1, c.getItensCompra().size());
    }
}
