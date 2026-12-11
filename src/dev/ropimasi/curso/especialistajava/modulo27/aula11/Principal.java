package dev.ropimasi.curso.especialistajava.modulo27.aula11;

import java.util.List;
import dev.ropimasi.curso.especialistajava.modulo27.aula11.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula11.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

		produtos.stream().filter(Produto::temEstoque)
				.map(Produto::getFabricante)
				.distinct() // Tem que ter o método .equals() implementado na classe dos elementos.
				.forEach(System.out::println);
		
		// OBS: Fabricante é um Record, então já possi .equals() implementado pelo compilador.

	}

}
