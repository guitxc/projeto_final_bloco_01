package ecommerce_jogos.controller;

import java.util.*;

import ecommerce_jogos.model.Produto;
import ecommerce_jogos.repository.EcommerceRepository;

public class EcommerceJogosController implements EcommerceRepository{
	
	private List<Produto> listaProdutos = new ArrayList<>();
	private int idContador = 0;

	@Override
	public void listarTudo() {
		for (Produto p : listaProdutos) {
			p.visualizar();
		}
	}

	@Override
	public void listarPorId(int id) {
		Optional<Produto> produto= buscarNaCollection(id);
		
		if (produto.isPresent()) {
			produto.get().visualizar();
		}
		else {
			System.out.printf("O produto com o id %d não foi encontrada!%n", id);
		}
	}
		

	@Override
	public void cadastrar(Produto produto) {
		listaProdutos.add(produto);
		System.out.printf("O produto: %s com o id: %d foi criado com sucesso!%n", produto.getNome(), produto.getId());
	}

	@Override
	public void atualizar(Produto produto) {
		Optional<Produto> buscaProduto = buscarNaCollection(produto.getId());
		
		if (buscaProduto.isPresent()) {
			listaProdutos.set(listaProdutos.indexOf(buscaProduto.get()), produto);					
			System.out.printf("\nO produto: %s com o id: %d foi atualizada com sucesso!",produto.getNome(), produto.getId());
		} else
			System.out.printf("\nO produto com o id %d não foi encontrada!%n", produto.getId());
		
	}

	@Override
	public void deletar(int id) {
		Optional<Produto> produto = buscarNaCollection(id);
		
		if (produto.isPresent()) {
			if (listaProdutos.remove(produto.get())) {
				System.out.printf("\nO produto com o id: %d foi excluida com sucesso!", id);
			}
		} else {
			System.out.printf("\nO produto com o id: %d não foi encontrada!%n", id);
		}
	}
		
	
	public Optional<Produto> buscarNaCollection(int id) {
        for (Produto p : listaProdutos) {
            if (p.getId() == id) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
	}
	
	public int gerarId() {
		return ++idContador;
	}
}
