package dev.ropimasi.curso.especialistajava.modulo27.aula06;

import java.util.List;
import java.util.Optional;
import dev.ropimasi.curso.especialistajava.modulo27.aula06.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula06.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

		Optional<Produto> produtoOpt = produtos.stream()
				.filter(Produto::temEstoque)
				.filter(Produto::isInativo)
				//.findFirst();
				.findAny();

		Produto produto = produtoOpt.orElseThrow(() ->
				new RuntimeException("Elemento não encontrado."));
		
		System.out.println(produto);

	}

}
