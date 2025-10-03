package br.com.rpires;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import br.com.rpires.dao.ClienteDAO;
import br.com.rpires.dao.IClienteDAO;
import br.com.rpires.domain.Cliente;

public class ClienteTest {

	@BeforeAll
	public static void initSchema() throws Exception {
		br.com.rpires.dao.jdbc.SchemaLoader.init();
	}

	@Test
	public void cadastrarTest() throws Exception {
		IClienteDAO dao = new ClienteDAO();

		Cliente cliente = new Cliente();
		cliente.setCodigo("C-" + System.currentTimeMillis());
		cliente.setNome("Rodrigo Pires");

		Integer qtd = dao.cadastrar(cliente);
		assertNotNull(qtd, "Quantidade retornada não pode ser nula");
		assertTrue(qtd == 1, "Deve ter inserido 1 registro");

		Cliente clienteBD = dao.consultar(cliente.getCodigo());
		assertNotNull(clienteBD, "Cliente buscado não pode ser nulo");
		assertNotNull(clienteBD.getId(), "ID do cliente no BD não pode ser nulo");
		assertEquals(cliente.getCodigo(), clienteBD.getCodigo(), "Código deve ser igual");
		assertEquals(cliente.getNome(), clienteBD.getNome(), "Nome deve ser igual");

		Integer qtdDel = dao.excluir(clienteBD);
		assertNotNull(qtdDel, "Retorno da exclusão não pode ser nulo");
		assertTrue(qtdDel >= 1, "Deve ter removido ao menos 1 registro");
	}
}