package br.org.gefal.models.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum StatusUsuario {

	ATIVO(1), INATIVO(2), PENDENTE(3);

	@JsonValue
	private Integer codigoStatus;

	private StatusUsuario(Integer codigoStatus) {
		this.codigoStatus = codigoStatus;
	}

	public Integer getCodigoStatus() {
		return codigoStatus;
	}

}
