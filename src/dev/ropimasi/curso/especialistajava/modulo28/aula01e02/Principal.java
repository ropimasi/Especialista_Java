package dev.ropimasi.curso.especialistajava.modulo28.aula01e02;

import java.io.File;
import java.io.IOException;

public class Principal {

	public static void main(String[] args) throws IOException {
		
		File pasta1 = new File("/home/habibi/teste1/docs");
		System.out.printf("Pasta1 criada: %b%n", pasta1.mkdir());
		
		File pasta2 = new File("/home/habibi/teste1/fotos/viagens");
		System.out.printf("Pasta2 criada: %b%n", pasta2.mkdir());
		
		File pasta3 = new File("/home/habibi/teste1/fotos/viagens");
		System.out.printf("Pasta3 criada c/ mkdirs: %b%n", pasta3.mkdirs());
		
		// Associar path inválido à variável File não gera erro na execução.
		File arquivo1 = new File("C:\\temp\\contrato.txt");
		
		File arquivo2 = new File("/home/habibi/teste1/docs/contrato.txt");
		
		// Sobrecarga que separa path da pasta parent, e arquivo propriamente dito.
		File arquivo3 = new File("/home/habibi/teste1/docs" , "contrato.txt");
		
		File arquivo4 = new File(pasta1 , "contrato.txt");
		System.out.printf("Arquivo4 criado: %b%n", arquivo4.createNewFile());
		
	}

}
