package dev.ropimasi.curso.especialistajava.modulo27.aula09;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import dev.ropimasi.curso.especialistajava.modulo27.aula09.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula09.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

System.out.println("----");
		
		boolean temProdutoComEstoque = produtos.stream()
				.peek(System.out::println)
				.filter(Produto::temEstoque)
				.anyMatch(Produto::temEstoque);
		
		System.out.println(temProdutoComEstoque);
		
		System.out.println("----");
		
		boolean temProdutoComEstoque2 = produtos.stream()
				.peek(System.out::println)
				.filter(Produto::temEstoque)
				.sorted(Comparator.comparingInt(Produto::getQuantidade))
				.anyMatch(Produto::temEstoque);
		
		System.out.println(temProdutoComEstoque2);

		System.out.println("----");
		
		Optional<Produto> produtoOpt = produtos.stream()
				.peek(System.out::println)
				.filter(Produto::temEstoque)
				.findFirst();
		
		System.out.println(produtoOpt
//				.orElseThrow(RuntimeException::new));
				.orElseGet(() -> new Produto("vazio", null, 0, null, null)));
		
		System.out.println("----");
		
		Optional<Produto> produtoOpt2 = produtos.stream()
				.peek(System.out::println)
				.filter(Produto::temEstoque)
				.sorted()
//				.sorted(Comparator.comparingInt(Produto::getQuantidade))
				.findFirst();
		
		System.out.println(produtoOpt2
//				.orElseThrow(RuntimeException::new));
				.orElseGet(() -> new Produto("vazio", null, 0, null, null)));

	}

}
