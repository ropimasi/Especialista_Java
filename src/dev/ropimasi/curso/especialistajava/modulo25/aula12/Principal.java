package dev.ropimasi.curso.especialistajava.modulo25.aula12;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Function;
import dev.ropimasi.curso.especialistajava.modulo25.aula12.estoque.Produto;



public class Principal {

	public static void main(String[] args) {
		var produtos = new ArrayList<Produto>();
		produtos.add(new Produto("Sabão", new BigDecimal("9.9"), 11));
		produtos.add(new Produto("Leite", new BigDecimal("3.4"), 22));
		produtos.add(new Produto("Macarrão", new BigDecimal("9.3"), 0));
		produtos.add(new Produto("Cerveja", new BigDecimal("5.8"), 14));
		produtos.add(new Produto("Arroz", new BigDecimal("15.9"), 0));
		produtos.add(new Produto("Chocolate", new BigDecimal("25.1"), 10, Produto.Status.INATIVO));
//		for (Produto produto : produtos) {
//			System.out.println(produto);
//		}
		System.out.println("--- sem ordem ---");
		produtos.forEach(produto -> System.out.println(produto));
		
		// exemplo de ordenação usando lambda implementando um comparator.
		produtos.sort((p1, p2) -> p1.getNome().compareTo(p2.getNome()));
		System.out.println("--- lambda comparator por nome ---");
		produtos.forEach(produto -> System.out.println(produto));
		// exemplo de ordenação usando lambda implementando um comparator.
		produtos.sort((p1, p2) -> Integer.compare(p1.getQuantidade(), p2.getQuantidade()));
		System.out.println("--- lambda comparator por quantidade ---");
		produtos.forEach(produto -> System.out.println(produto));

		// desordenando...
		produtos.sort((p1, p2) -> p1.getNome().compareTo(p2.getNome()));
		System.out.println("--- lambda comparator por nome ---");
		produtos.forEach(produto -> System.out.println(produto));
		// exemplo de ordenação usando lambda implementando uma function.
		Function<Produto, Integer> function1 = produto -> produto.getQuantidade();
		produtos.sort(Comparator.comparing(function1));
		System.out.println("--- lambda function por quantidade ---");
		produtos.forEach(produto -> System.out.println(produto));
		
		// desordenando...
		produtos.sort((p1, p2) -> p1.getNome().compareTo(p2.getNome()));
		System.out.println("--- lambda comparator por nome ---");
		produtos.forEach(produto -> System.out.println(produto));
		// exemplo de ordenação usando lambda implementando uma function.
		Function<Produto, String> function2 = produto -> produto.getNome();
		produtos.sort(Comparator.comparing(function1).thenComparing(function2));
		System.out.println("--- lambda function por quantidade e nome ---");
		produtos.forEach(produto -> System.out.println(produto));
		
		// exemplo enxuto da ordenação por quantidade usando lambda implementando uma function.
		produtos.sort(Comparator.comparing(produto -> produto.getQuantidade()));
		System.out.println("--- enxuta lambda function por quantidade ---");
		produtos.forEach(produto -> System.out.println(produto));
		
		// exemplo de ordenação usando lambda implementando uma function que isa tipo primitivo.
		produtos.sort(Comparator.comparingInt(produto -> produto.getQuantidade()));
		System.out.println("--- lambda function tipo primitivo por quantidade ---");
		produtos.forEach(produto -> System.out.println(produto));
		
		
	}

}