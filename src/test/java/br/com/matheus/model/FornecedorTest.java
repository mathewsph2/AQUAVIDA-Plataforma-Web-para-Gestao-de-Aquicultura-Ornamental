package br.com.matheus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.ArrayList;

class FornecedorTest {

    @Test
    void deveRetornarIdCorreto() {
        Fornecedor f = new Fornecedor();
        f.setId(5);
        assertEquals(5, f.getId());
    }

    @Test
    void deveRetornarNomeCorreto() {
        Fornecedor f = new Fornecedor();
        f.setNome("Fornecedor A");
        assertEquals("Fornecedor A", f.getNome());
    }

    @Test
    void deveRetornarCnpjCpfCorreto() {
        Fornecedor f = new Fornecedor();
        f.setCnpjCpf("12345678000199");
        assertEquals("12345678000199", f.getCnpjCpf());
    }

    @Test
    void deveRetornarEmailCorreto() {
        Fornecedor f = new Fornecedor();
        f.setEmail("fornecedor@email.com");
        assertEquals("fornecedor@email.com", f.getEmail());
    }

    @Test
    void deveRetornarTelefoneCorreto() {
        Fornecedor f = new Fornecedor();
        f.setTelefone("32988887777");
        assertEquals("32988887777", f.getTelefone());
    }

    @Test
    void deveRetornarEnderecoCorreto() {
        Fornecedor f = new Fornecedor();
        f.setEndereco("Av. Brasil, 1000");
        assertEquals("Av. Brasil, 1000", f.getEndereco());
    }

    @Test
    void deveRetornarListaDeComprasCorreta() {
        Fornecedor f = new Fornecedor();
        List<Compra> compras = new ArrayList<>();
        Compra c = new Compra();
        compras.add(c);
        f.setCompras(compras);
        assertEquals(1, f.getCompras().size());
    }

    @Test
    void deveRetornarListaDePeixesCorreta() {
        Fornecedor f = new Fornecedor();
        List<Peixe> peixes = new ArrayList<>();
        Peixe p = new Peixe();
        peixes.add(p);
        f.setPeixes(peixes);
        assertEquals(1, f.getPeixes().size());
    }
}
