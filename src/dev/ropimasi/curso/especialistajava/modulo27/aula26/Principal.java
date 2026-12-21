package dev.ropimasi.curso.especialistajava.modulo27.aula26;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Random;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Principal {

	public static void main(String[] args) {
		String[] nomes = { "Maria", "Sebastião", "João" };
		Arrays.stream(nomes)					// retorna um array de string.
				.map(String::toUpperCase)		// continua um array de string.
				.sorted()
				.forEach(System.out::println);
	
		
		// Stream infinito.
//		Stream.iterate(
//				new BigDecimal("1000"), 
//				valorAnterior -> valorAnterior.subtract(new BigDecimal("10")))
//				.forEach(System.out::println);
		
		
		// Stream finito.
		Stream.iterate(
				new BigDecimal("1000"),
				valorAnterior -> valorAnterior.compareTo(BigDecimal.ZERO) >= 0,
				valorAnterior -> valorAnterior.subtract(new BigDecimal("10")))
				.forEach(System.out::println);
		
		
		// Um stream vazio.
		Stream<Integer> stream = Stream.empty();
		
		
		// Stream de varargs.
		Stream.of(1,2,3)
				.forEach(System.out::println);
		
		double total = DoubleStream.of(24.1 , 24.2 , 24.3 , 24.4).sum();
		System.out.println(total);
		
		Stream<Integer> stream1 = Stream.of(1, 2, 3);
		Stream<Integer> stream2 = Stream.of(9, 8, 7);
		Stream.concat(stream1, stream2)
				.forEach(System.out::println);
		
		IntStream.range(1, 10)
				.forEach(System.out::println);
		
		IntStream.rangeClosed(1, 10)
		.forEach(System.out::println);

		IntStream.rangeClosed(1, 10)
				.skip(3)	// saltar os n primeiros elementos.
				.forEach(System.out::println);
		
		Random random = new Random();
		Stream.generate(() -> random.nextInt(9) + 1)
				.distinct()
				.limit(6)
				.forEach(System.out::println);
		
	}

}
