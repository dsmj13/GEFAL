package br.org.gefal.models.dtos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class SetorDTO {

    private Long id;
    private String nome;
    private String corIdentificacao;
    @JsonProperty("lotes")
    private List<LoteDTO> lotesDTO;
    @JsonProperty("feira")
    private FeiraDTO feiraDTO;
	
	
}
