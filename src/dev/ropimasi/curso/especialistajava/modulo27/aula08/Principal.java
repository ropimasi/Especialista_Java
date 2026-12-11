package dev.ropimasi.curso.especialistajava.modulo27.aula08;

import java.util.Comparator;
import java.util.List;
import dev.ropimasi.curso.especialistajava.modulo27.aula08.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula08.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

		produtos.stream().filter(Produto::temEstoque)
				.forEach(p -> System.out.printf("%s = %d un.%n",
						p.getNome(), p.getQuantidade()));

		System.out.println("----");
		
		// Usando .sorted() que depende da implementação da interface Comparable na classe produto.
		produtos.stream().filter(Produto::temEstoque)
				.sorted()
				.forEach(p -> System.out.printf("%s = %d un.%n",
						p.getNome(), p.getQuantidade()));

		System.out.println("----");
		
		// Usando .sorted(Comparator) que NÃO depende da implementação da interface Comparable na classe produto.
		produtos.stream().filter(Produto::temEstoque)
//				.sorted(Comparator.comparingInt(p -> p.getQuantidade()))
				.sorted(Comparator.comparingInt(Produto::getQuantidade))
				.forEach(p -> System.out.printf("%s = %d un.%n",
						p.getNome(), p.getQuantidade()));


		
	}

}
