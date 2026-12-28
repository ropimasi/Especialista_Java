package dev.ropimasi.curso.especialistajava.modulo28.aula09;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;



public class Principal {

	public static void main(String[] args) throws IOException {
		
		// Byte-oriented stream, ler arquivo.
		
		File arquivoOrigem = new File("docs/contrato.txt");
				
		try (InputStream is = new FileInputStream(arquivoOrigem)) {
			int conteudo;
			while ((conteudo = is.read()) != -1) {
				System.out.print((char) conteudo);
			}
			
		} catch (FileNotFoundException e) {
			throw new RuntimeException("Arquivo não encontrado: ", e);
		}catch (IOException e) {
			throw new RuntimeException("Erro de I/O: ", e);
		}		
		
	}

}
