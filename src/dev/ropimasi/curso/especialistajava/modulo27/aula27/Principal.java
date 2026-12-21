package dev.ropimasi.curso.especialistajava.modulo27.aula27;

import java.util.Objects;
import java.util.stream.Stream;

public class Principal {

	public static void main(String[] args) {
		
		Stream.of("João", null, "Maria", "Sebastião", null)
				.filter(nome -> nome != null)
				.forEach(System.out::println);
		
		Stream.of("João", null, "Maria", "Sebastião", null)
				.filter(nome -> nome == null)
				.forEach(System.out::println);
		
		Stream.of("João", null, "Maria", "Sebastião", null)
				.filter(Objects::nonNull)
				.forEach(System.out::println);
	}

}
