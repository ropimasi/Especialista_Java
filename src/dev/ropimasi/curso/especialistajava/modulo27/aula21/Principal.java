package dev.ropimasi.curso.especialistajava.modulo27.aula21;

import java.util.List;
import java.util.stream.Collectors;
import dev.ropimasi.curso.especialistajava.modulo27.aula21.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula21.estoque.Categoria;
import dev.ropimasi.curso.especialistajava.modulo27.aula21.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

		List<Categoria> categorias = produtos.stream()
				.filter(p -> p.temEstoque())
				.flatMap(p-> p.getCategorias().stream())
				.distinct()
				//.collect(Collectors.toUnmodifiableList());
				.toList();
		
		System.out.println(categorias);
		
		
	}

}
