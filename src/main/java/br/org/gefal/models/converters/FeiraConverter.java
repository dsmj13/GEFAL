package br.org.gefal.models.converters;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import br.org.gefal.models.dtos.FeiraDTO;
import br.org.gefal.models.entities.Feira;

public class FeiraConverter {

	private FeiraConverter() {
		
	}
	
	public static FeiraDTO toDTO(Feira feira) {
        if (feira == null) {
            return null;
        }

         var feiraDTO = FeiraDTO.builder()
                .id(feira.getId())
                .nome(feira.getNome())
                .dataEvento(feira.getDataEvento().toString())
                .feiraPermanente(feira.getFeiraPermanente().equals(1)) 
                .cep(feira.getCep())
                .estado(feira.getEstado())
                .cidade(feira.getCidade())
                .endereco(feira.getEndereco()) 
                .complemento(feira.getComplemento())
                .numero(feira.getNumero())
                .build();
         
         if (feira.getSetores() != null && !feira.getSetores().isEmpty()) {
        	 feiraDTO.setSetoresDTO(feira.getSetores().stream()
                     .map(SetorConverter::toDTO)
                     .collect(Collectors.toList()));
         }
         return feiraDTO;
    }

    public static Feira toEntity(FeiraDTO feiraDTO) {
        if (feiraDTO == null) {
            return null;
        }

        var feira = Feira.builder()
                .id(feiraDTO.getId())
                .nome(feiraDTO.getNome())
                .dataEvento(LocalDateTime.parse(feiraDTO.getDataEvento()))
                .feiraPermanente(Boolean.TRUE.equals(feiraDTO.getFeiraPermanente()) ?  1: 2)
                .cep(feiraDTO.getCep())
                .estado(feiraDTO.getEstado())
                .cidade(feiraDTO.getCidade())
                .endereco(feiraDTO.getEndereco())
                .complemento(feiraDTO.getComplemento())
                .numero(feiraDTO.getNumero())
                .build();
        
        if (feiraDTO.getSetoresDTO() != null && !feiraDTO.getSetoresDTO().isEmpty()) {
       	 feira.setSetores(feiraDTO.getSetoresDTO().stream()
                    .map(SetorConverter::toEntity)
                    .collect(Collectors.toList()));
        }
        return feira;
    }
}