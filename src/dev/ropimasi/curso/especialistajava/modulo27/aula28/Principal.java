package dev.ropimasi.curso.especialistajava.modulo27.aula28;

import java.util.ArrayList;
import java.util.List;
import dev.ropimasi.curso.especialistajava.modulo27.aula28.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula28.estoque.Fabricante;
import dev.ropimasi.curso.especialistajava.modulo27.aula28.estoque.Produto;

public class Principal {

	public static void main(String[] args) {
		
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();
		
		// 1ª versão: com efeito colateral, dependencia de variável externa.
		List<Fabricante> fabricantes = new ArrayList<Fabricante>();
		
		produtos.stream()
				.filter(Produto::temEstoque)
				.forEach(p -> {
					if (!fabricantes.contains(p.getFabricante())) {
						fabricantes.add(p.getFabricante());
					}
				});
		
		System.out.println(fabricantes);

		
		System.out.println("--------");
		
		// 2ª versão: sem efeito colateral, independente, função pura.
		List<Fabricante> fabricantes2 = produtos.stream()
				.filter(Produto::temEstoque)
				.map(p -> p.getFabricante())
				.distinct()
				.toList();
		
		System.out.println(fabricantes2);
		
		
		
	}

}
