package dev.ropimasi.curso.especialistajava.modulo28.aula04;

import java.io.File;

public class Principal {

	public static void main(String[] args) {
		
		// Renomear a pasta 'docs'.
		File pasta1 = new File("docs");
		File pasta2 = new File("documentos");
		
		System.out.println(pasta1.renameTo(pasta2)); // Não é uma operação atômica.
		
		// Excluir a pasta 'documentos'.
		System.out.println(pasta2.delete()); // Só exclue pasta vazia.
		
		File arquivo1 = new File(pasta2, "contrato.txt");
		System.out.println(arquivo1.delete()); 
		System.out.println(pasta2.delete());
		
	}

}
