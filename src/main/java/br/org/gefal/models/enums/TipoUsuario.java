package br.org.gefal.models.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoUsuario {

	ORGANIZADOR(1), FEIRANTE(2);

	@JsonValue
	private Integer codigoTipoUsuario;

	private TipoUsuario(Integer codigoTipoUsuario) {
		this.codigoTipoUsuario = codigoTipoUsuario;
	}

	public Integer getCodigoTipoUsuario() {
		return codigoTipoUsuario;
	}
}
