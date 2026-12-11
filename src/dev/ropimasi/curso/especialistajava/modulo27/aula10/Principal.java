package dev.ropimasi.curso.especialistajava.modulo27.aula10;

import java.util.List;
import dev.ropimasi.curso.especialistajava.modulo27.aula10.estoque.Fabricante;
import dev.ropimasi.curso.especialistajava.modulo27.aula10.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula10.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();

		for (Produto produto : produtos) {
			if (produto.temEstoque()) {
				Fabricante fabricante = produto.getFabricante();
				System.out.println(fabricante);
			}
		}
		
		System.out.println("----");
		
		produtos.stream().filter(Produto::temEstoque)
				.map(Produto::getFabricante)
//				.map(p -> p.getFabricante())
				.forEach(System.out::println);
		
		
	}

}
