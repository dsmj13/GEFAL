package br.org.gefal.services;

import br.org.gefal.models.dtos.UsuarioDTO;

public interface EmailService {

	void enviarEmail(UsuarioDTO usuario);
	
}
