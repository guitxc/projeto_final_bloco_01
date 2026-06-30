package ecommerce_jogos.repository;

import ecommerce_jogos.model.Produto;

public interface EcommerceRepository {
	
	// CRUD
	public void listarTudo();
	public void listarPorId(int id);
	public void cadastrar(Produto produto);
	public void atualizar(Produto produto);
	public void deletar(int id);
}
