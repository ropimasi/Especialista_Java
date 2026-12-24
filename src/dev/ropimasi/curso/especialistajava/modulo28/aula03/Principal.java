package dev.ropimasi.curso.especialistajava.modulo28.aula03;

import java.io.File;
import java.io.IOException;

public class Principal {

	public static void main(String[] args) throws IOException {
		
		// Caminho absoluto, inicia da raiz:
		File arquivo1 = new File("/home/habibi/teste1/docs/contrato.txt");
		System.out.println(arquivo1);
		System.out.println();
		
		// Caminho relativo, inicia do contexto da aplicação:
		File arquivo2 = new File("docs/contrato.txt");
		System.out.println(arquivo2);
		System.out.println();
		
		File arquivo3 = new File("../docs/contrato.txt");
		System.out.println(arquivo3);
		System.out.println();
		System.out.println(arquivo3.getPath());
		System.out.println(arquivo3.getAbsolutePath());
		System.out.println(arquivo3.getCanonicalFile());
		System.out.println(arquivo3.getAbsoluteFile());
		System.out.println(arquivo3.getCanonicalFile());
		
		
	}

}
