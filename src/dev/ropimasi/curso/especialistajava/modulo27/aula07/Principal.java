package dev.ropimasi.curso.especialistajava.modulo27.aula07;

import java.util.List;
import dev.ropimasi.curso.especialistajava.modulo27.aula07.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula07.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

		boolean temAlgoEstoque = produtos.stream()
				.peek(System.out::println)
				.anyMatch(Produto::temEstoque);
		System.out.println(temAlgoEstoque);
		
		produtos.stream().forEach(p -> p.setQuantidade(0));
		
		temAlgoEstoque = produtos.stream()
				.peek(System.out::println)
				.anyMatch(Produto::temEstoque);
		System.out.println(temAlgoEstoque);
		
		System.out.println("----");
		
		var cadastroProduto2 = new CadastroProduto();
		List<Produto> produtos2 = cadastroProduto2.obterTodos();

		boolean todosTemEstoque = produtos2.stream()
				.peek(System.out::println)
				.allMatch(Produto::temEstoque);
		System.out.println(todosTemEstoque);
		
		produtos2.stream().forEach(
				p -> p.setQuantidade((p.getQuantidade() <= 0)? 1 : p.getQuantidade()));
		
		todosTemEstoque = produtos2.stream()
				.peek(System.out::println)
				.allMatch(Produto::temEstoque);
		System.out.println(todosTemEstoque);
		
		System.out.println("----");
		
		var cadastroProduto3 = new CadastroProduto();
		List<Produto> produtos3 = cadastroProduto3.obterTodos();

		boolean nenhumTemEstoque = produtos3.stream()
				.peek(System.out::println)
				.noneMatch(Produto::temEstoque);
		System.out.println(nenhumTemEstoque);
		
		produtos3.stream().forEach(
				p -> p.setQuantidade(0));
		
		nenhumTemEstoque = produtos3.stream()
				.peek(System.out::println)
				.noneMatch(Produto::temEstoque);
		System.out.println(nenhumTemEstoque);
		
		System.out.println("----");
		
	}

}
