package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



class UsuarioTest {

    @Test
    void deveRetornarIdCorreto() {
        Usuario u = new Usuario();
        u.setId(1);
        assertEquals(1, u.getId());
    }

    @Test
    void deveRetornarNomeCorreto() {
        Usuario u = new Usuario();
        u.setNome("Marluce");
        assertEquals("Marluce", u.getNome());
    }

    @Test
    void deveRetornarEmailCorreto() {
        Usuario u = new Usuario();
        u.setEmail("usuario@email.com");
        assertEquals("usuario@email.com", u.getEmail());
    }

    @Test
    void deveRetornarSenhaCorreta() {
        Usuario u = new Usuario();
        u.setSenha("senha123");
        assertEquals("senha123", u.getSenha());
    }

    @Test
    void deveRetornarPerfilCorreto() {
        Usuario u = new Usuario();
        u.setPerfil(Perfil.ADMIN);
        assertEquals(Perfil.ADMIN, u.getPerfil());
    }

    @Test
    void deveRetornarToStringCorreto() {
        Usuario u = new Usuario();
        u.setId(1);
        u.setNome("Marluce");
        u.setPerfil(Perfil.OPERADOR);
        u.setEmail("marluce@email.com");

        String esperado = "Usuario [id=1, nome=Marluce, perfil=OPERADOR, email=marluce@email.com]";
        assertEquals(esperado, u.toString());
    }

}
