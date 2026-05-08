package br.org.gefal.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class EnderecoDTO {
	
	private Long id;
	private String cep;
	private String logradouro;
	private String complemento;
	private Long numero;
	private PessoaDTO pessoaDTO;

}
