package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.sql.Timestamp;

class ParametroAguaTest {

    @Test
    void deveDetectarTemperaturaForaDoIdeal() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(30.0);
        assertTrue(p.estaForaDoIdeal());
    }

    @Test
    void deveDetectarPhForaDoIdeal() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(25.0);
        p.setPh(8.0);
        assertTrue(p.estaForaDoIdeal());
    }

    @Test
    void deveDetectarAmoniaForaDoIdeal() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(25.0);
        p.setPh(7.0);
        p.setAmonia(1.0);
        assertTrue(p.estaForaDoIdeal());
    }

    @Test
    void deveDetectarNitritoForaDoIdeal() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(25.0);
        p.setPh(7.0);
        p.setAmonia(0.1);
        p.setNitrito(0.5);
        assertTrue(p.estaForaDoIdeal());
    }

    @Test
    void deveEstarDentroDoIdeal() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(25.0);
        p.setPh(7.0);
        p.setAmonia(0.1);
        p.setNitrito(0.1);
        assertFalse(p.estaForaDoIdeal());
    }

    @Test
    void deveRetornarIdCorreto() {
        ParametroAgua p = new ParametroAgua();
        p.setId(10);
        assertEquals(10, p.getId());
    }

    @Test
    void deveRetornarTanqueCorreto() {
        Tanque t = new Tanque();
        t.setDescricao("Tanque de teste");
        ParametroAgua p = new ParametroAgua();
        p.setTanque(t);
        assertEquals("Tanque de teste", p.getTanque().getDescricao());
    }

    @Test
    void deveRetornarDataHoraCorreta() {
        Timestamp ts = Timestamp.valueOf("2026-05-20 23:48:00");
        ParametroAgua p = new ParametroAgua();
        p.setDataHora(ts);
        assertEquals(ts, p.getDataHora());
    }

    @Test
    void deveRetornarTemperaturaCorreta() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(26.5);
        assertEquals(26.5, p.getTemperatura());
    }

    @Test
    void deveRetornarPhCorreto() {
        ParametroAgua p = new ParametroAgua();
        p.setPh(7.2);
        assertEquals(7.2, p.getPh());
    }

    @Test
    void deveRetornarAmoniaCorreta() {
        ParametroAgua p = new ParametroAgua();
        p.setAmonia(0.3);
        assertEquals(0.3, p.getAmonia());
    }

    @Test
    void deveRetornarOxigenioCorreto() {
        ParametroAgua p = new ParametroAgua();
        p.setOxigenio(5.0);
        assertEquals(5.0, p.getOxigenio());
    }

    @Test
    void deveRetornarNitritoCorreto() {
        ParametroAgua p = new ParametroAgua();
        p.setNitrito(0.2);
        assertEquals(0.2, p.getNitrito());
    }

    @Test
    void deveRetornarObservacoesCorretas() {
        ParametroAgua p = new ParametroAgua();
        p.setObservacoes("Teste de parâmetros");
        assertEquals("Teste de parâmetros", p.getObservacoes());
    }

    @Test
    void deveRetornarToStringCorreto() {
        Tanque t = new Tanque();
        t.setDescricao("Tanque A");
        ParametroAgua p = new ParametroAgua();
        p.setId(1);
        p.setTanque(t);
        p.setTemperatura(25.0);

        String esperado = "ParametroAgua [id=1, tanque=Tanque A, temperatura=25.0]";
        assertEquals(esperado, p.toString());
    }



    @Test
    void naoDeveEstarForaDoIdealComTemperaturaIgualLimiteInferior() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(20.0);
        p.setPh(7.0);
        p.setAmonia(0.1);
        p.setNitrito(0.1);
        assertFalse(p.estaForaDoIdeal());
    }

    @Test
    void naoDeveEstarForaDoIdealComTemperaturaIgualLimiteSuperior() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(28.0);
        p.setPh(7.0);
        p.setAmonia(0.1);
        p.setNitrito(0.1);
        assertFalse(p.estaForaDoIdeal());
    }

    @Test
    void naoDeveEstarForaDoIdealComPhIgualLimiteInferior() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(25.0);
        p.setPh(6.5);
        p.setAmonia(0.1);
        p.setNitrito(0.1);
        assertFalse(p.estaForaDoIdeal());
    }

    @Test
    void naoDeveEstarForaDoIdealComPhIgualLimiteSuperior() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(25.0);
        p.setPh(7.5);
        p.setAmonia(0.1);
        p.setNitrito(0.1);
        assertFalse(p.estaForaDoIdeal());
    }

    @Test
    void naoDeveEstarForaDoIdealComAmoniaIgualLimite() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(25.0);
        p.setPh(7.0);
        p.setAmonia(0.5);
        p.setNitrito(0.1);
        assertFalse(p.estaForaDoIdeal());
    }




     @Test
    void naoDeveEstarForaDoIdealComNitritoIgualLimite() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(25.0);
        p.setPh(7.0);
        p.setAmonia(0.1);
        p.setNitrito(0.3); // exatamente no limite
        assertFalse(p.estaForaDoIdeal(), "Nitrito igual a 0.3 não deve ser considerado fora do ideal");
    }

    @Test
    void deveEstarForaDoIdealComNitritoAcimaDoLimite() {
        ParametroAgua p = new ParametroAgua();
        p.setTemperatura(25.0);
        p.setPh(7.0);
        p.setAmonia(0.1);
        p.setNitrito(0.31); // acima do limite
        assertTrue(p.estaForaDoIdeal(), "Nitrito acima de 0.3 deve ser considerado fora do ideal");
    }

    





}
