package br.org.gefal.models.dtos;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoteDTO {
    private Long id;
    private String numeroLote;
    private BigDecimal largura;
    private BigDecimal comprimento;
    private Boolean temPontoEnergia;
    private Boolean temPontoAgua;
    @JsonProperty("setor")
    private SetorDTO setorDTO;
}
