package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TanqueTest {

    @Test
    void deveEstarLotadoQuandoOcupacaoIgualCapacidade() {
        Tanque t = new Tanque();
        t.setCapacidade(10);
        t.setOcupacao(10);
        assertTrue(t.estaLotado());
    }

    @Test
    void deveEstarLotadoQuandoOcupacaoMaiorQueCapacidade() {
        Tanque t = new Tanque();
        t.setCapacidade(10);
        t.setOcupacao(12);
        assertTrue(t.estaLotado());
    }

    @Test
    void naoDeveEstarLotadoQuandoOcupacaoMenorQueCapacidade() {
        Tanque t = new Tanque();
        t.setCapacidade(10);
        t.setOcupacao(5);
        assertFalse(t.estaLotado());
    }

    @Test
    void naoDeveEstarLotadoQuandoVazio() {
        Tanque t = new Tanque();
        t.setCapacidade(10);
        t.setOcupacao(0);
        assertFalse(t.estaLotado());
    }

    @Test
    void deveRetornarIdCorreto() {
        Tanque tanque = new Tanque();
        tanque.setId(10);
        assertEquals(10, tanque.getId());
    }

    @Test
    void deveRetornarNomeCorreto() {
        Tanque tanque = new Tanque();
        tanque.setNome("Tanque Principal");
        assertEquals("Tanque Principal", tanque.getNome());
    }

    @Test
    void deveRetornarCapacidadeCorreta() {
        Tanque tanque = new Tanque();
        tanque.setCapacidade(500);
        assertEquals(500, tanque.getCapacidade());
    }

    @Test
    void deveRetornarVolumeCorreto() {
        Tanque tanque = new Tanque();
        tanque.setVolume(120.5);
        assertEquals(120.5, tanque.getVolume());
    }

    @Test
    void deveRetornarTipoCorreto() {
        Tanque tanque = new Tanque();
        tanque.setTipo("Água");
        assertEquals("Água", tanque.getTipo());
    }

    @Test
    void deveRetornarLocalizacaoCorreta() {
        Tanque tanque = new Tanque();
        tanque.setLocalizacao("Setor A");
        assertEquals("Setor A", tanque.getLocalizacao());
    }

    @Test
    void deveRetornarAtivoCorreto() {
        Tanque tanque = new Tanque();
        tanque.setAtivo(false);
        assertFalse(tanque.isAtivo());
    }

    @Test
    void deveRetornarDescricaoCorreta() {
        Tanque tanque = new Tanque();
        tanque.setDescricao("Tanque de teste");
        assertEquals("Tanque de teste", tanque.getDescricao());
    }

    @Test
    void deveRetornarOcupacaoCorreta() {
        Tanque tanque = new Tanque();
        tanque.setOcupacao(200);
        assertEquals(200, tanque.getOcupacao());
    }

    @Test
    void deveEstarAtivoPorPadrao() {
        Tanque tanque = new Tanque();
        assertTrue(tanque.isAtivo(), "Tanque deveria iniciar como ativo");

    }
}