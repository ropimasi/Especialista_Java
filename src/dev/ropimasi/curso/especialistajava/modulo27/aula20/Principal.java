package dev.ropimasi.curso.especialistajava.modulo27.aula20;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import dev.ropimasi.curso.especialistajava.modulo27.aula20.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula20.estoque.Categoria;
import dev.ropimasi.curso.especialistajava.modulo27.aula20.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

		List<Categoria> categorias = produtos.stream()
				//.filter(Produto::temEstoque)
				.filter(p -> p.temEstoque())
				.flatMap(p-> p.getCategorias().stream())
				.distinct()
				//.collect(() -> new ArrayList<>(), ArrayList::add, ArrayList::addAll);
				//.collect(Collectors.toList()); // Não há garantia de qual implementação de lista.
				.collect(Collectors.toCollection(ArrayList::new)); // Garante o modo de implementação.
		
		System.out.println(categorias);
		
		
	}

}
