package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.sql.Timestamp;

class ReproducaoTest {

    @Test
    void deveRetornarIdCorreto() {
        Reproducao r = new Reproducao();
        r.setId(1);
        assertEquals(1, r.getId());
    }

    @Test
    void deveRetornarTanqueCorreto() {
        Tanque t = new Tanque();
        t.setNome("Tanque A");
        Reproducao r = new Reproducao();
        r.setTanque(t);
        assertEquals("Tanque A", r.getTanque().getNome());
    }

    @Test
    void deveRetornarPeixeCorreto() {
        Peixe p = new Peixe();
        p.setNome("Tilápia");
        Reproducao r = new Reproducao();
        r.setPeixe(p);
        assertEquals("Tilápia", r.getPeixe().getNome());
    }

    @Test
    void deveRetornarEspecieIdCorreto() {
        Reproducao r = new Reproducao();
        r.setEspecieId(99);
        assertEquals(99, r.getEspecieId());
    }

    @Test
    void deveRetornarUsuarioIdCorreto() {
        Reproducao r = new Reproducao();
        r.setUsuarioId(123);
        assertEquals(123, r.getUsuarioId());
    }

    @Test
    void deveRetornarDataInicioCorreta() {
        Timestamp ts = Timestamp.valueOf("2026-05-20 10:00:00");
        Reproducao r = new Reproducao();
        r.setDataInicio(ts);
        assertEquals(ts, r.getDataInicio());
    }

    @Test
    void deveRetornarDataNascimentoCorreta() {
        Timestamp ts = Timestamp.valueOf("2026-05-21 10:00:00");
        Reproducao r = new Reproducao();
        r.setDataNascimento(ts);
        assertEquals(ts, r.getDataNascimento());
    }

    @Test
    void deveRetornarDataReproducaoCorreta() {
        Timestamp ts = Timestamp.valueOf("2026-05-22 10:00:00");
        Reproducao r = new Reproducao();
        r.setDataReproducao(ts);
        assertEquals(ts, r.getDataReproducao());
    }

    @Test
    void deveRetornarQtdFilhotesCorreta() {
        Reproducao r = new Reproducao();
        r.setQtdFilhotes(50);
        assertEquals(50, r.getQtdFilhotes());
    }

    @Test
    void deveRetornarQuantidadeFilhotesCorreta() {
        Reproducao r = new Reproducao();
        r.setQuantidadeFilhotes(60);
        assertEquals(60, r.getQuantidadeFilhotes());
    }

    @Test
    void deveRetornarQuantidadeSobreviventesCorreta() {
        Reproducao r = new Reproducao();
        r.setQuantidadeSobreviventes(40);
        assertEquals(40, r.getQuantidadeSobreviventes());
    }

    @Test
    void deveRetornarStatusCorreto() {
        Reproducao r = new Reproducao();
        r.setStatus(true);
        assertTrue(r.isStatus());
    }

    @Test
    void deveRetornarObservacoesCorretas() {
        Reproducao r = new Reproducao();
        r.setObservacoes("Observação de teste");
        assertEquals("Observação de teste", r.getObservacoes());
    }


    @Test
    void deveRetornarStatusTrueQuandoSetado() {
        Reproducao r = new Reproducao();
        r.setStatus(true);
        assertTrue(r.isStatus(), "Status deveria ser true quando setado para true");
    }

    @Test
    void deveRetornarStatusFalseQuandoSetado() {
        Reproducao r = new Reproducao();
        r.setStatus(false);
        assertFalse(r.isStatus(), "Status deveria ser false quando setado para false");
    }



}
