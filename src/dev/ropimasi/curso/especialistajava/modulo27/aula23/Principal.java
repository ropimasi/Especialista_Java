package dev.ropimasi.curso.especialistajava.modulo27.aula23;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import dev.ropimasi.curso.especialistajava.modulo27.aula23.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula23.estoque.Fabricante;
import dev.ropimasi.curso.especialistajava.modulo27.aula23.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();
		
		Map<Fabricante, List<Produto>> produtoPorFabricante = produtos.stream()
				.filter(Produto::temEstoque)
				.collect(Collectors.groupingBy(Produto::getFabricante));
		
		produtoPorFabricante.forEach((fabricante, listaProduto) -> {
			System.out.println();
			System.out.println(fabricante.nome());
			System.out.println("--------");
			listaProduto.forEach(System.out::println);
			//listaProduto.forEach(p -> System.out.println(p.getNome()));
		});
		
	}

}
