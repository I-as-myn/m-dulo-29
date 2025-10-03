package br.com.rpires;

import br.com.rpires.dao.ProdutoDAO;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import br.com.rpires.domain.Produto;

import java.util.List;

public class ProdutoTest {

    private final ProdutoDAO dao = new ProdutoDAO();

    @BeforeAll
    public static void initSchema() throws Exception {
        br.com.rpires.dao.jdbc.SchemaLoader.init();
    }

    @Test
    public void testCadastrarEBuscar() throws Exception {
        Produto p = new Produto();
        p.setCodigo("P-" + System.currentTimeMillis());
        p.setNome("Notebook Teste");
        p.setDescricao("Notebook para testes");
        p.setPreco(3500.0);

        Integer cadastrou = dao.cadastrar(p);
        assertTrue(cadastrou > 0);

        Produto buscado = dao.consultar(p.getCodigo());
        assertNotNull(buscado);
        assertEquals(p.getNome(), buscado.getNome());
    }

    @Test
    public void testAtualizar() throws Exception {
        Produto p = new Produto();
        p.setCodigo("P-" + System.currentTimeMillis());
        p.setNome("Mouse Teste");
        p.setDescricao("Mouse para testes");
        p.setPreco(100.0);
        dao.cadastrar(p);

        p.setPreco(120.0);
        Integer atualizou = dao.atualizar(p);
        assertTrue(atualizou > 0);

        Produto atualizado = dao.consultar(p.getCodigo());
        assertNotNull(atualizado);
        assertEquals(120.0, atualizado.getPreco());
    }

    @Test
    public void testBuscarTodos() throws Exception {
        List<Produto> lista = dao.buscarTodos();
        assertNotNull(lista);
    }

    @Test
    public void testExcluir() throws Exception {
        Produto p = new Produto();
        p.setCodigo("P-" + System.currentTimeMillis());
        p.setNome("Teclado Teste");
        p.setDescricao("Teclado para testes");
        p.setPreco(200.0);
        dao.cadastrar(p);

        Integer excluiu = dao.excluir(p);
        assertTrue(excluiu > 0);

        Produto excluido = dao.consultar(p.getCodigo());
        assertNull(excluido);
    }
}


