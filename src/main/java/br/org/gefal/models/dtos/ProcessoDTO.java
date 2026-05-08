package br.org.gefal.models.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProcessoDTO {

	private Long id;
	private String titulo;
	private String descricao;
	private String status;
	@JsonProperty("numero_processo")
	private Long numeroProcesso;
	@JsonProperty("data_abertura")
	private String dataAbertura;
	@JsonProperty("data_ultima_atualizacao")
	private String dataAtualizacao;
	private Double honorarios;
	@JsonProperty("pessoa")
	private PessoaDTO pessoaDTO;
}
