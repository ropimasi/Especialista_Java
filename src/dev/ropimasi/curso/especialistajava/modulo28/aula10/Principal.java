package dev.ropimasi.curso.especialistajava.modulo28.aula10;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;



public class Principal {

	public static void main(String[] args) throws IOException {
		
		File arquivoOrigem = new File("docs/foto1.png");
		File arquivoDestino = new File("docs/foto2.png");
				
		try (InputStream is = new FileInputStream(arquivoOrigem);
				OutputStream os = new FileOutputStream(arquivoDestino)) {
			int conteudo;
			byte[] conteudoBuffer = new byte[1024]; // 1Kb.
			int qtdeBytes;
			
			while ((qtdeBytes = is.read(conteudoBuffer)) > 0) {
				//System.out.print((char) conteudo);
				//os.write(conteudoBuffer);
				os.write(conteudoBuffer, 0, qtdeBytes);
			}
			
		} catch (FileNotFoundException e) {
			throw new RuntimeException("Arquivo não encontrado: ", e);
		} catch (IOException e) {
			throw new RuntimeException("Erro de I/O: ", e);
		}		
		
	}

}
