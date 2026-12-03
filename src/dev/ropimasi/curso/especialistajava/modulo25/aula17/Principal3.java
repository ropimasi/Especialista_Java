package dev.ropimasi.curso.especialistajava.modulo25.aula17;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.Predicate;

public class Principal3 {

    public static void main(String[] args) {
		var funcionarios = new ArrayList<Funcionario>();
		funcionarios.add(new Funcionario("João", new BigDecimal("19000"), true));
		funcionarios.add(new Funcionario("Maria", new BigDecimal("5000"), true));
		funcionarios.add(new Funcionario("Manoel", new BigDecimal("13000"), true));
		funcionarios.add(new Funcionario("Sebastião", new BigDecimal("12000"), false));

		
		
		// TODO: remover funcionários inativos
		funcionarios.removeIf(Funcionario::isInativo);
		
//		Predicate<Funcionario> funcInativoPredicate = (Funcionario f1) -> f1.isInativo(); 
//		funcionarios.removeIf(funcInativoPredicate);
		
//		Iterator<Funcionario> funcionariosIterator = funcionarios.iterator();
//		while (funcionariosIterator.hasNext()) {
//			Funcionario funcionario = funcionariosIterator.next();
//			if (funcionario.isInativo()) {
//				funcionariosIterator.remove();
//			}
//		}
		
		

		// TODO: ordenar funcionários pelo valor do salário
		funcionarios.sort(Comparator.comparing(Funcionario::getSalario));
		
//		funcionarios.sort(Comparator.comparing((f1) -> f1.getSalario()));
		
//		funcionarios.sort(new Comparator<Funcionario>() {
//			@Override
//			public int compare(Funcionario f1, Funcionario f2) {
//				return f1.getSalario().compareTo(f2.getSalario());
//			}
//		});
		
		
		
		// TODO: iterar e imprimir funcionários usando o método estático imprimir
		funcionarios.forEach(Principal3::imprimir);
		
//		funcionarios.forEach((f1) -> imprimir(f1));
		
//		for (Funcionario funcionario : funcionarios) {
//			imprimir(funcionario);
//		}
		
	}

	private static void imprimir(Funcionario funcionario) {
		// TODO implementar a impressão do nome, salário e impostos (20%)
		System.out.println("Nome: " + funcionario.getNome()
				+ ", Salário: " + funcionario.getSalario() + ", Impostos: "
				+ funcionario.getSalario().multiply(new BigDecimal("0.2")));
	}

}