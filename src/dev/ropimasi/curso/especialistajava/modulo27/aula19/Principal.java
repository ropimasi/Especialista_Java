package dev.ropimasi.curso.especialistajava.modulo27.aula19;

import java.util.ArrayList;
import java.util.List;
import dev.ropimasi.curso.especialistajava.modulo27.aula19.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula19.estoque.Categoria;
import dev.ropimasi.curso.especialistajava.modulo27.aula19.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

//		List<Categoria> categorias = produtos.stream()
//				//.filter(Produto::temEstoque)
//				.filter(p -> p.temEstoque()) // alternativa mesmo resultado.
//				.flatMap(p-> p.getCategorias().stream())
//				.distinct()
//				// .forEach(System.out::println); // em vez de imprimir.
//				.collect(() -> new ArrayList<>(), // guardar numa collection.
//						(lista, elemento) -> lista.add(elemento),
//						(lista1, lista2) -> lista1.addAll(lista2));
//		
//		System.out.println(categorias);
		
		
		// Com method references:
		List<Categoria> categorias = produtos.stream()
				//.filter(Produto::temEstoque)
				.filter(p -> p.temEstoque()) // alternativa mesmo resultado.
				.flatMap(p-> p.getCategorias().stream())
				.distinct()
				// .forEach(System.out::println); // em vez de imprimir.
				.collect(() -> new ArrayList<>(), ArrayList::add, ArrayList::addAll);
		
		System.out.println(categorias);
		
		
	}

}
