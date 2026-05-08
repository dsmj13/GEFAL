package br.org.gefal.services;

import br.org.gefal.models.dtos.UsuarioDTO;

public interface UsuarioService {

	UsuarioDTO buscarUsuarioPorEmail(String email);
	
	UsuarioDTO buscarUsuarioPorEmailOuCpfPessoa(String credenciais);
	
	UsuarioDTO salvarUsuario(UsuarioDTO usuarioDTO);
	
	void atualizar(Long id, UsuarioDTO usuarioDTO);
	
	UsuarioDTO validarConvite(String token);
}
