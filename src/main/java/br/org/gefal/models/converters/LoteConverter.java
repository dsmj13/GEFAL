package br.org.gefal.models.converters;

import br.org.gefal.models.dtos.LoteDTO;
import br.org.gefal.models.entities.Lote;

public class LoteConverter {

	private LoteConverter() {}

    public static LoteDTO toDTO(Lote lote) {
        if (lote == null) return null;

        return LoteDTO.builder()
                .id(lote.getId())
                .numeroLote(lote.getNumeroLote())
                .largura(lote.getLargura())
                .comprimento(lote.getComprimento())
                .temPontoEnergia(lote.getTemPontoEnergia())
                .temPontoAgua(lote.getTemPontoAgua())
                .build();
    }

    public static Lote toEntity(LoteDTO dto) {
        if (dto == null) return null;

        return Lote.builder()
                .id(dto.getId())
                .numeroLote(dto.getNumeroLote())
                .largura(dto.getLargura())
                .comprimento(dto.getComprimento())
                .temPontoEnergia(dto.getTemPontoEnergia())
                .temPontoAgua(dto.getTemPontoAgua())
                .build();
    }
}
