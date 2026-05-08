package br.org.gefal.models.dtos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FeiraDTO {

	private Long id;
	private String nome;
	private String dataEvento;
	private Boolean feiraPermanente;
	private String cep;
	private String estado;
	private String cidade;
	private String endereco;
	private String complemento;
	private Integer numero;
	@JsonProperty("setores")
	private List<SetorDTO> setoresDTO;
}
