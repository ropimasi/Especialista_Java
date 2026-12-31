package dev.ropimasi.curso.especialistajava.modulo28.aula11e12;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

public class Principal {

	public static void main(String[] args) {
		File arquivoOrigem = new File("docs/contrato.txt");
		StringBuilder texto = new StringBuilder();
		
		try (Reader leitor = new FileReader(arquivoOrigem);) {
			char[] conteudo = new char[1000];
			int qtdeLida;
			
			while ((qtdeLida = leitor.read(conteudo)) > 0) {
				texto.append(conteudo, 0, qtdeLida);
			}
			
		} catch (IOException e) {
			throw new RuntimeException("Erro de I/O ", e);
		}

		System.out.println(texto);
		

	}

}
