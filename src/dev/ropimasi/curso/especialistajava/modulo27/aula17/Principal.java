package dev.ropimasi.curso.especialistajava.modulo27.aula17;

import java.util.List;
import dev.ropimasi.curso.especialistajava.modulo27.aula17.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula17.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();
		
		int totalEstoque = produtos.stream()
				.mapToInt(Produto::getQuantidade)
				.reduce(0, Integer::sum);
		
		System.out.println(totalEstoque);
		
		int totalEstoque2 = produtos.stream()
				.mapToInt(Produto::getQuantidade)
				.sum();
		
		System.out.println(totalEstoque2);
		
		double mediaQuantidade = produtos.stream()
				.mapToInt(Produto::getQuantidade)
				.average() // Aqui retorna um Optional.
				.orElseThrow(() -> new RuntimeException("Não há elementos para possibilitar o cãlculo da média."));
		
		System.out.println(mediaQuantidade);
		
		long totalProdutosComEstoque = produtos.stream()
				.filter(Produto::temEstoque)
				.count();
		
		System.out.println(totalProdutosComEstoque);

	}

}
