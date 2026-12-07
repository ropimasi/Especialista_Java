package dev.ropimasi.curso.especialistajava.modulo26.aula10;

import java.util.Optional;
import java.util.OptionalInt;

public class Principal {

	public static void main(String[] args) {
		
//		int resultado = dividir(10, 2);
//		Optional<Integer> resultadoOptional = dividir(10, 0);
		OptionalInt resultadoOptional = dividir(10, 3);
		
		resultadoOptional.ifPresentOrElse(
				resultado -> System.out.println("Resultado: " + resultado),
				() -> System.out.println("Não foi possível realizar a divisão"));

	}

//	private static int dividir(int i, int j) {
//		return i / j;
//	}
	
//	private static Optional<Integer> dividir(int i, int j) {
//		if (j == 0) return Optional<Integer>.empty();
//		return Optional<Integer>.of(i / j);

	private static OptionalInt dividir(int i, int j) {
		if (j == 0) return OptionalInt.empty();
		return OptionalInt.of(i / j);
	}

}
