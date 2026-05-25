package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.ArrayList;

class PeixeTest {

    @Test
    void deveRetornarIdCorreto() {
        Peixe p = new Peixe();
        p.setId(1);
        assertEquals(1, p.getId());
    }

    @Test
    void deveRetornarNomeCorreto() {
        Peixe p = new Peixe();
        p.setNome("Tilápia");
        assertEquals("Tilápia", p.getNome());
    }

    @Test
    void deveRetornarEspecieCorreta() {
        Peixe p = new Peixe();
        p.setEspecie("Oreochromis niloticus");
        assertEquals("Oreochromis niloticus", p.getEspecie());
    }

    @Test
    void deveRetornarPorteCorreto() {
        Peixe p = new Peixe();
        p.setPorte("Médio");
        assertEquals("Médio", p.getPorte());
    }

    @Test
    void deveRetornarComportamentoCorreto() {
        Peixe p = new Peixe();
        p.setComportamento("Pacífico");
        assertEquals("Pacífico", p.getComportamento());
    }

    @Test
    void deveRetornarItensVendaCorretos() {
        Peixe p = new Peixe();
        List<ItemVenda> itens = new ArrayList<>();
        ItemVenda item = new ItemVenda();
        itens.add(item);
        p.setItensVenda(itens);
        assertEquals(1, p.getItensVenda().size());
    }

    @Test
    void deveRetornarToStringCorreto() {
        Peixe p = new Peixe();
        p.setId(1);
        p.setNome("Tilápia");
        p.setEspecie("Oreochromis niloticus");
        p.setPorte("Médio");
        p.setComportamento("Pacífico");

        String esperado = "Peixe [id=1, nome=Tilápia, especie=Oreochromis niloticus, porte=Médio, comportamento=Pacífico]";
        assertEquals(esperado, p.toString());
    }
}
