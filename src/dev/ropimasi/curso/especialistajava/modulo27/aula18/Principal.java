package dev.ropimasi.curso.especialistajava.modulo27.aula18;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import dev.ropimasi.curso.especialistajava.modulo27.aula18.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula18.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();
		
		long menorQuantidadeEstoque = produtos.stream()
				.filter(Produto::temEstoque)
				.mapToLong(Produto::getQuantidade)
				.min()
				.orElseThrow(() ->
						new RuntimeException("Não há quantidades de produtos para verificar a menor quantidade."));

		System.out.println(menorQuantidadeEstoque);
		
		
		Produto produtoMaisBarato = produtos.stream()
				.filter(Produto::temEstoque)
//				.min(Comparator.comparing(Produto::getPreco))
				.max(Comparator.comparing(Produto::getPreco))
				.orElseThrow(() -> new RuntimeException("Produto mais barato não encontrado."));
		
		System.out.println(produtoMaisBarato);
	}

}
