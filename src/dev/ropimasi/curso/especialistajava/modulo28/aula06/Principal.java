package dev.ropimasi.curso.especialistajava.modulo28.aula06;

import java.io.File;
import java.io.IOException;

public class Principal {

	public static void main(String[] args) throws IOException {
		
		File pasta = new File("docs").getCanonicalFile();

		File[] arquivos = pasta.listFiles();
		if (arquivos != null) {
			for (File arquivo : arquivos) {
				System.out.println(arquivo.getName());
			}
		}
		
		System.out.println("========");
		
		// arquivos = pasta.listFiles(f -> f.isFile());
		arquivos = pasta.listFiles(File::isFile);
		if (arquivos != null) {
			for (File arquivo : arquivos) {
				System.out.println(arquivo.getName());
			}
		}
		
		System.out.println("========");
		
		// arquivos = pasta.listFiles(f -> f.isFile());
		arquivos = pasta.listFiles(File::isDirectory);
		if (arquivos != null) {
			for (File arquivo : arquivos) {
				System.out.println(arquivo.getName());
			}
		}
		
		System.out.println("========");
		
		arquivos = pasta.listFiles((dir, nome) -> nome.startsWith("c"));
		if (arquivos != null) {
			for (File arquivo : arquivos) {
				System.out.println(arquivo.getName());
			}
		}
		
	}

}
