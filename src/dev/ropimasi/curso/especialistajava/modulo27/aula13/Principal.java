package dev.ropimasi.curso.especialistajava.modulo27.aula13;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import dev.ropimasi.curso.especialistajava.modulo27.aula13.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula13.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

//		Stream<Integer> stream = produtos.stream()
//				.filter(Produto::temEstoque)
//				.map(Produto::getQuantidade); // retorna Stream<Integer>, boxing.
//		
//		stream.forEach((Integer num) -> System.out.println(num * 2)); // unboxing.
		
//		IntStream stream = produtos.stream()
//				.filter(Produto::temEstoque)
//				.mapToInt(Produto::getQuantidade)
//				.sorted();
//		
//		stream.forEach(num -> System.out.println(num * 2));
		
		produtos.stream()
				.filter(Produto::temEstoque)
				.mapToInt(Produto::getQuantidade)
				.sorted()
				.forEach(num -> System.out.println(num * 2));
		
		// OBS: também existe LongStream, e DoubleStream.
	}

}
