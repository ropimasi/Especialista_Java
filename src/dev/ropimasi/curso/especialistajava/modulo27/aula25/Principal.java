package dev.ropimasi.curso.especialistajava.modulo27.aula25;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import dev.ropimasi.curso.especialistajava.modulo27.aula25.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula25.estoque.Fabricante;
import dev.ropimasi.curso.especialistajava.modulo27.aula25.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();
		
		Map<Fabricante, List<Produto>> produtosPorFabricante = produtos.stream()
				.collect(Collectors.groupingBy(p -> p.getFabricante()));
		
		produtosPorFabricante.forEach(
				(chave, valor) -> {
					System.out.println();
					System.out.println(chave);
					System.out.println("--------");
					valor.forEach(System.out::println);
				});
		
		
		System.out.println("\n========");
		
		
		Map<Boolean, List<Produto>> produtosPorEstoque = produtos.stream()
				.collect(Collectors.partitioningBy(p -> p.temEstoque()));
		
		produtosPorEstoque.forEach(
				(chave, valor) -> {
					System.out.println();
					System.out.println(chave);
					System.out.println("--------");
					valor.forEach(System.out::println);
				});
		
	}

}
