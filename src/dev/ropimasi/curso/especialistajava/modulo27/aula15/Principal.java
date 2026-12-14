package dev.ropimasi.curso.especialistajava.modulo27.aula15;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import dev.ropimasi.curso.especialistajava.modulo27.aula15.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula15.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var cadastroProduto = new CadastroProduto();
		List<Produto> produtos = cadastroProduto.obterTodos();
		
		// Alternativa intuitiva.
//		Optional<BigDecimal> totalOpt = produtos.stream()
//				.map(p -> p.getPreco().multiply(new BigDecimal(p.getQuantidade())))
//				.reduce(BigDecimal::add);
//		
//		System.out.println(totalOpt.orElse(BigDecimal.ZERO));
		
		// Alternativa usando um novo método implementado na classe Produto (.getValorEstoque()):
//		Optional<BigDecimal> totalEstoqueOpt = produtos.stream()
//				.map(Produto::getValorEstoque)
//				.reduce(BigDecimal::add);
//		
//		System.out.println(totalEstoqueOpt.orElse(BigDecimal.ZERO));
		
		// Alternativa sem .map() e sem Optional:		
		BigDecimal total = produtos.stream()
				.reduce(BigDecimal.ZERO, (subtotal, proximoProduto) -> {
					BigDecimal valorEstoqueProduto = proximoProduto.getPreco()
							.multiply(new BigDecimal(proximoProduto.getQuantidade()));
					return subtotal.add(valorEstoqueProduto);
				}, BigDecimal::add);
		
		System.out.println(total);
		
		
		
		
	}

}
