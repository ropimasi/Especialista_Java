package dev.ropimasi.curso.especialistajava.modulo27.aula12;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import dev.ropimasi.curso.especialistajava.modulo27.aula12.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula12.estoque.Categoria;
import dev.ropimasi.curso.especialistajava.modulo27.aula12.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

		/*		Stream<Set<Categoria>> stream = produtos.stream().filter(Produto::temEstoque)
						.map(Produto::getCategorias);
		
		//		stream.forEach(obj -> System.out.println(
		//				obj.getClass().getName() + " - " + obj));
				
				stream.forEach(obj -> {
					obj.stream().forEach(System.out::println);
				});*/
		
		
		/*Stream<Stream<Categoria>> stream = produtos.stream()
				.filter(Produto::temEstoque)
				.map(p -> p.getCategorias().stream());
		
		stream.forEach(obj -> {
			obj.forEach(System.out::println);
		});*/
		
		
//		Stream<Categoria> stream = produtos.stream()
//				.filter(Produto::temEstoque)
//				.flatMap(p -> p.getCategorias().stream())
//				.distinct();
//
//		stream.forEach(cat -> {
//			System.out.println( cat.getClass().getName() + " - " + cat);
//		});
		
		produtos.stream()
				.filter(Produto::temEstoque)
				.flatMap(p -> p.getCategorias().stream())
				.distinct()
				.forEach(System.out::println);
		
	}

}
