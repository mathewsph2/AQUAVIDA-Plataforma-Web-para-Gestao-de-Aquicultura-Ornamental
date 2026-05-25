package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.sql.Timestamp;

class NewsletterTest {

    @Test
    void deveRetornarEmailCorreto() {
        Newsletter n = new Newsletter();
        n.setEmail("teste@email.com");
        assertEquals("teste@email.com", n.getEmail());
    }

    @Test
    void deveRetornarDataHoraCadastroCorreta() {
        Timestamp ts = Timestamp.valueOf("2026-05-20 23:39:00");
        Newsletter n = new Newsletter();
        n.setDataHoraCadastro(ts);
        assertEquals(ts, n.getDataHoraCadastro());
    }
}
