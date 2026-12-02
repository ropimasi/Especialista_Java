package dev.ropimasi.curso.especialistajava.modulo25.aula13;

import dev.ropimasi.curso.especialistajava.modulo25.aula13.estoque.Produto;

import java.util.function.Consumer;
import java.util.function.ToIntFunction;

public class Principal1 {

	public static void main(String[] args) {
		ToIntFunction<Produto> function1 = produto -> produto.getQuantidade();
		Consumer<Produto> consumer1 = produto -> produto.inativar();

		ToIntFunction<Produto> function2 = Produto::getQuantidade;
		Consumer<Produto> consumer2 = Produto::inativar;
	}
	
}