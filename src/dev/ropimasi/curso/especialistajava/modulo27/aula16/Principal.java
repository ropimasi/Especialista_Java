package dev.ropimasi.curso.especialistajava.modulo27.aula16;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import dev.ropimasi.curso.especialistajava.modulo27.aula16.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula16.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		
		//List<Produto> produtos = cadastroProduto.obterTodos();
		List<Produto> produtos = new ArrayList<Produto>();

		int maiorQuantidade = produtos.stream()
				.mapToInt(Produto::getQuantidade)
				.reduce(0, Integer::max);
		
		System.out.println(maiorQuantidade);
		
		
		// Usando .reduce() sem quantidade inicial, usando Optional.
		//List<Produto> produtos2 = cadastroProduto.obterTodos();
		List<Produto> produtos2 = new ArrayList<Produto>();

		// Sem valor inicial no reduce, retorno com Optional.
		OptionalInt maiorQuantidade2Opt = produtos2.stream()
				.mapToInt(Produto::getQuantidade)
				.reduce(Integer::max);
		
		System.out.println(maiorQuantidade2Opt.orElseThrow(() ->
				new RuntimeException("Lista vazia.")));

	}

}
