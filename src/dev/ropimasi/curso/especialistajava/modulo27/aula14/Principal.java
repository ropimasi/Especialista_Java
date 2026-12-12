package dev.ropimasi.curso.especialistajava.modulo27.aula14;

import java.util.List;
import java.util.OptionalInt;
import java.util.function.IntBinaryOperator;
import dev.ropimasi.curso.especialistajava.modulo27.aula14.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula14.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

		// # Obter a somatória de itens no esotque (redução de stream).
		
//		IntBinaryOperator operacaoSoma = (subtotal, valor) -> {
//			System.out.println(subtotal + " + " + valor);
//			return subtotal + valor;
//		};
//		
//		OptionalInt totalEstoque = produtos.stream()
//				.mapToInt(Produto::getQuantidade)
//				.reduce(operacaoSoma);
//		
//		System.out.println(totalEstoque.orElseGet(()-> 0));
		
		// ----
		
//		IntBinaryOperator operacaoSoma = (subtotal, valor) -> subtotal + valor;
//		
//		OptionalInt totalEstoque = produtos.stream()
//				.mapToInt(Produto::getQuantidade)
//				.reduce(operacaoSoma);
//		
//		System.out.println(totalEstoque.orElseGet(()-> 0));		
		
		// ----
		
		OptionalInt totalEstoque = produtos.stream()
				.mapToInt(Produto::getQuantidade)
//				.reduce((subtotal, valor) -> subtotal + valor);
				.reduce(Integer::sum); // alternativa.
		
		System.out.println(totalEstoque.orElseGet(()-> 0));	
		
		// # Obter a quantidade máxima dentre os itens no esotque (redução de stream).
		
		OptionalInt maximoEstoque = produtos.stream()
				.mapToInt(Produto::getQuantidade)
				.reduce((x, y) -> (x >= y) ? x : y );
//				.reduce(Integer::max); // alternativa.
		
		System.out.println(maximoEstoque.orElseGet(()-> 0));			

		// # Obter a quantidade mínima dentre os itens no esotque (redução de stream).
		
		OptionalInt minimoEstoque = produtos.stream()
				.mapToInt(Produto::getQuantidade)
//				.reduce((x, y) -> (x <= y) ? x : y );
				.reduce(Integer::min); // alternativa.
		
		System.out.println(minimoEstoque.orElseGet(()-> 0));			
		
		
	}

}
