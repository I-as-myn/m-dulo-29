/**
 * 
 */
package br.com.rpires.dao;

import br.com.rpires.domain.Cliente;

public interface IClienteDAO {

	
	public Integer cadastrar(Cliente cliente) throws Exception;

	public Cliente consultar(String codigo) throws Exception;

	public Integer excluir(Cliente clienteBD) throws Exception;

	public java.util.List<Cliente> buscarTodos() throws Exception;

	public Integer atualizar(Cliente cliente) throws Exception;

}
