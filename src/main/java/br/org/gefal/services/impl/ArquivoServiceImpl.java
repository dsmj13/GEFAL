package br.org.gefal.services.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.jboss.logging.Logger;

import br.org.gefal.services.ArquivoService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ArquivoServiceImpl implements ArquivoService {

	@Inject
	Logger log;

	@Override
	public void writeFile(File dir, String fileName, byte[] bytes) throws IOException {
		if(!dir.isDirectory()) {
			dir.mkdirs();
		}
		try (FileOutputStream fileOutputStream = new FileOutputStream(new File(dir.getAbsolutePath().concat(File.separator).concat(fileName)))) {
			fileOutputStream.write(bytes);
		}
	}

	@Override
	public void readFile() {
//		File diretorio = new File(FILE_DIRECTORY);
//		FileReader reader;
//		try {
//			File arquivo = extrairUltimoArquivo(diretorio.listFiles());
//			reader = new FileReader(arquivo);
//			JsonArray jsonArray = new JsonArray(IOUtils.toString(reader));
//			jsonArray.forEach(value ->{
//				log.info(value);
//			});
//			log.info("Encerrando leitura dos dados");
//			reader.close();
//		} 
//		catch(IOException e ) {
//			log.info(e.getMessage());
//		}
//		catch(ParseException e) {
//			log.info("Houve um problema ao gerar a data atual");
//		}
//		catch (NoSuchElementException e) {
//			log.info("Não foi encontrado arquivo para ser processado");
//		}

	}

	@Override
	public void deleteFile() {
		// TODO Auto-generated method stub

	}

//	private File extrairUltimoArquivo(File arquivos[]) throws ParseException, NoSuchElementException {
//		String dataAtual = DateUtil.converteDateToString(new Date(), "dd-MM-yyyy");
//		List<File> arquivosDiarios = Arrays.stream(arquivos)
//				.filter(nome -> nome.getName().contains(dataAtual))
//				.collect(Collectors.toList());
//		log.warn("Quantidade de arquivos encontrados: " + arquivosDiarios.size());
//		Collections.sort(arquivosDiarios, Collections.reverseOrder());
//		log.warn(arquivosDiarios.toString());
//		Optional<File> arquivoRecente = Optional.ofNullable(arquivosDiarios.isEmpty() ? null : arquivosDiarios.get(0));
//		return arquivoRecente.get();
//	}
//	
//	private String gerarNomeArquivo() throws ParseException {
//		return new StringBuilder(FILE_DIRECTORY)
//				.append("SICONT-")
//				.append(".json")
//				.toString();
//	}
}
