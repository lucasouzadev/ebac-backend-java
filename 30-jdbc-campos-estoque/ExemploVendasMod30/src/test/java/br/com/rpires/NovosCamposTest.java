package br.com.rpires;

import java.math.BigDecimal;
import org.junit.Test;

import br.com.rpires.dao.ClienteDAO;
import br.com.rpires.dao.ProdutoDAO;
import br.com.rpires.domain.Cliente;
import br.com.rpires.domain.Produto;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class NovosCamposTest {
    @Test
    public void gravaEAtualizaEmailDoCliente() throws Exception {
        ClienteDAO dao = new ClienteDAO();
        Cliente cliente = new Cliente();
        cliente.setCpf(10000000001L);
        cliente.setNome("Ana");
        cliente.setTel(1100000000L);
        cliente.setEnd("Rua de teste");
        cliente.setNumero(10);
        cliente.setCidade("São Paulo");
        cliente.setEstado("SP");
        cliente.setEmail("ana@example.com");

        assertTrue(dao.cadastrar(cliente));
        try {
            assertEquals("ana@example.com", dao.consultar(cliente.getCpf()).getEmail());
            cliente.setEmail("ana.novo@example.com");
            dao.alterar(cliente);
            assertEquals("ana.novo@example.com", dao.consultar(cliente.getCpf()).getEmail());
        } finally {
            dao.excluir(cliente.getCpf());
        }
    }

    @Test
    public void gravaEAtualizaCategoriaDoProduto() throws Exception {
        ProdutoDAO dao = new ProdutoDAO();
        Produto produto = new Produto();
        produto.setCodigo("MOD30");
        produto.setNome("Caderno");
        produto.setDescricao("Caderno de teste");
        produto.setValor(new BigDecimal("19.90"));
        produto.setCategoria("Papelaria");

        assertTrue(dao.cadastrar(produto));
        try {
            assertEquals("Papelaria", dao.consultar(produto.getCodigo()).getCategoria());
            produto.setCategoria("Material escolar");
            dao.alterar(produto);
            assertEquals("Material escolar", dao.consultar(produto.getCodigo()).getCategoria());
        } finally {
            dao.excluir(produto.getCodigo());
        }
    }
}
