package br.org.gefal.models.converters;

import java.util.stream.Collectors;

import br.org.gefal.models.dtos.SetorDTO;
import br.org.gefal.models.entities.Setor;

public class SetorConverter {

	private SetorConverter() {}

    public static SetorDTO toDTO(Setor setor) {
        if (setor == null) return null;
        
        var setorDTO = SetorDTO.builder()
                .id(setor.getId())
                .nome(setor.getNome())
                .corIdentificacao(setor.getCorIdentificacao())
                .build();
        
        if (setor.getLotes() != null && !setor.getLotes().isEmpty()) {
        	setorDTO.setLotesDTO (setor.getLotes().stream()
                    .map(LoteConverter::toDTO)
                    .collect(Collectors.toList()));
        }
        return setorDTO;
    }

    public static Setor toEntity(SetorDTO setorDTO) {
        if (setorDTO == null) return null;
        
        var setor = Setor.builder()
                .id(setorDTO.getId())
                .nome(setorDTO.getNome())
                .corIdentificacao(setorDTO.getCorIdentificacao())
                .build();
        if (setorDTO.getLotesDTO() != null && !setorDTO.getLotesDTO().isEmpty()) {
        	setor.setLotes (setorDTO.getLotesDTO().stream()
                    .map(LoteConverter::toEntity)
                    .collect(Collectors.toList()));
        }
        return setor;
    }
}
