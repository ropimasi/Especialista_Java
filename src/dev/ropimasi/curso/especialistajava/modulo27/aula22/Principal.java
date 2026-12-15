package dev.ropimasi.curso.especialistajava.modulo27.aula22;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import dev.ropimasi.curso.especialistajava.modulo27.aula22.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula22.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();
		
		Map<String, Integer> estoque = produtos.stream()
				.filter(Produto::temEstoque)
				//.collect(Collectors.toMap(p -> p.getNome(), p -> p.getQuantidade()));
				.collect(Collectors.toMap(Produto::getNome, Produto::getQuantidade));
		
		System.out.println(estoque);
		
	}

}
