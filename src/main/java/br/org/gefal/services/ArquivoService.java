package br.org.gefal.services;

import java.io.File;
import java.io.IOException;

public interface ArquivoService {
	
	void readFile();
	
	void deleteFile();

	void writeFile(File dir, String nomeArquivo, byte[] bytes) throws IOException;
}
