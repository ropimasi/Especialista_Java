package dev.ropimasi.curso.especialistajava.modulo27.aula24;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import dev.ropimasi.curso.especialistajava.modulo27.aula24.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula24.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();
		
		Map<String, Long> produtosPorFabricante = produtos.stream()
				.filter(Produto::temEstoque)
				.collect(Collectors.groupingBy(
						p -> p.getFabricante().nome(),
						Collectors.counting()));
		
		System.out.println(produtosPorFabricante);
		
		Map<String, Integer> estoquePorFabricante = produtos.stream()
				.filter(Produto::temEstoque)
				.collect(Collectors.groupingBy(
						p -> p.getFabricante().nome(),
						Collectors.summingInt(Produto::getQuantidade)));
		
		System.out.println(estoquePorFabricante);
		
		
	}

}
