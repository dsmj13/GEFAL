package br.org.gefal.models.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AlocacaoDTO {
	
	
	private Long id;
	@JsonProperty("pessoa")
	private PessoaDTO pessoaDTO;
	@JsonProperty("lote")
    private LoteDTO loteDTO;
}
