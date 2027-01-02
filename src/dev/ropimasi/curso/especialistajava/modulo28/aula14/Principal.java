package dev.ropimasi.curso.especialistajava.modulo28.aula14;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Principal {

	public static void main(String[] args) {
		
		File arquivoOrigem = new File ("docs/lista.txt");
		
		try (BufferedReader leitor = new BufferedReader(new FileReader(arquivoOrigem))) {
			String linha = null;
			
			while ((linha = leitor.readLine()) != null) {
				System.out.println(linha);
			}
			
		} catch (IOException e) {
			throw new RuntimeException("Erro de I/O ", e);
		} 

	}

}
