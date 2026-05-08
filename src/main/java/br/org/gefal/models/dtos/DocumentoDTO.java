package br.org.gefal.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentoDTO {

	private Long id;
	private String nomeArquivo;
	private String caminhoArquivo;
	private String dataCriacao;
	private String tipo;
	private ProcessoDTO processoDTO;
	
}
