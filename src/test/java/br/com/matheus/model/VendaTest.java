package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.sql.Timestamp;

class VendaTest {

    @Test
    void deveCalcularTotalCorretamente() {
        Venda v = new Venda();
        v.setValorTotal(150.75);
        assertEquals(150.75, v.calcularTotal());
    }

    @Test
    void deveRetornarIdCorreto() {
        Venda v = new Venda();
        v.setId(10);
        assertEquals(10, v.getId());
    }

    @Test
    void deveRetornarClienteCorreto() {
        Cliente c = new Cliente();
        c.setNome("Matheus");
        Venda v = new Venda();
        v.setCliente(c);
        assertEquals("Matheus", v.getCliente().getNome());
    }

    @Test
    void deveRetornarUsuarioIdCorreto() {
        Venda v = new Venda();
        v.setUsuarioId(123);
        assertEquals(123, v.getUsuarioId());
    }

    @Test
    void deveRetornarDataVendaCorreta() {
        Timestamp ts = Timestamp.valueOf("2026-05-20 23:42:00");
        Venda v = new Venda();
        v.setDataVenda(ts);
        assertEquals(ts, v.getDataVenda());
    }

    @Test
    void deveRetornarValorTotalCorreto() {
        Venda v = new Venda();
        v.setValorTotal(200.0);
        assertEquals(200.0, v.getValorTotal());
    }

    @Test
    void deveRetornarFormaPagtoCorreta() {
        Venda v = new Venda();
        v.setFormaPagto("Cartão");
        assertEquals("Cartão", v.getFormaPagto());
    }

    @Test
    void deveRetornarObservacoesCorretas() {
        Venda v = new Venda();
        v.setObservacoes("Venda teste");
        assertEquals("Venda teste", v.getObservacoes());
    }

    @Test
    void deveRetornarToStringCorreto() {
        Cliente c = new Cliente();
        c.setNome("Matheus");
        Venda v = new Venda();
        v.setId(1);
        v.setCliente(c);
        v.setValorTotal(300.0);

        String esperado = "Venda [id=1, cliente=Matheus, valorTotal=300.0]";
        assertEquals(esperado, v.toString());
    }
}
