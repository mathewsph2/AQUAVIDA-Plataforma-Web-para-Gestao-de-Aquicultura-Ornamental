package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.ArrayList;



class ClienteTest {

    @Test
    void deveRetornarIdCorreto() {
        Cliente c = new Cliente();
        c.setId(10);
        assertEquals(10, c.getId());
    }

    @Test
    void deveRetornarNomeCorreto() {
        Cliente c = new Cliente();
        c.setNome("Matheus");
        assertEquals("Matheus", c.getNome());
    }

    

    @Test
    void deveRetornarCpfCnpjCorreto() {
        Cliente c = new Cliente();
        c.setCpfCnpj("12345678900");
        assertEquals("12345678900", c.getCpfCnpj());
    }

    @Test
    void deveRetornarTelefoneCorreto() {
        Cliente c = new Cliente();
        c.setTelefone("32999999999");
        assertEquals("32999999999", c.getTelefone());
    }

    @Test
    void deveRetornarEmailCorreto() {
        Cliente c = new Cliente();
        c.setEmail("teste@email.com");
        assertEquals("teste@email.com", c.getEmail());
    }

    @Test
    void deveRetornarEnderecoCorreto() {
        Cliente c = new Cliente();
        c.setEndereco("Rua A, 123");
        assertEquals("Rua A, 123", c.getEndereco());
    }

    @Test
    void deveRetornarSenhaCorreta() {
        Cliente c = new Cliente();
        c.setSenha("senha123");
        assertEquals("senha123", c.getSenha());
    }

    @Test
    void deveRetornarListaDeVendasCorreta() {
        Cliente c = new Cliente();
        List<Venda> vendas = new ArrayList<>();
        Venda v = new Venda();
        vendas.add(v);
        c.setVendas(vendas);
        assertEquals(1, c.getVendas().size());
    }



    @Test
    void deveRetornarTipoCorreto() {
        Cliente c = new Cliente();
        c.setTipo(TipoCliente.LOJISTA);
        assertEquals(TipoCliente.LOJISTA, c.getTipo());
    }

    @Test
    void deveRetornarToStringCorreto() {
        Cliente c = new Cliente();
        c.setId(1);
        c.setNome("Marluce");
        c.setTipo(TipoCliente.DOMESTICO);
        c.setEmail("marluce@email.com");

        String esperado = "Cliente [id=1, nome=Marluce, tipo=DOMESTICO, email=marluce@email.com]";
        assertEquals(esperado, c.toString());
    }

    
}
