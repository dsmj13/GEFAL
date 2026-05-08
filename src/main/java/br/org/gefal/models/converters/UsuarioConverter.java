package br.org.gefal.models.converters;

import java.util.Set;

import br.org.gefal.models.dtos.UsuarioDTO;
import br.org.gefal.models.entities.Usuario;

public class UsuarioConverter {

	private UsuarioConverter() {

	}

	public static UsuarioDTO toDTO(Usuario usuario) {
		var usuarioDTO = UsuarioDTO.builder().id(usuario.getId()).email(usuario.getUsername())
				.password(usuario.getSenha()).groups(Set.of(usuario.getTipoUsuario().toString()))
				.tipoUsuario(usuario.getTipoUsuario()).statusUsuario(usuario.getStatusUsuario())
				.googleSub(usuario.getGoogleSub()).tokenConviete(usuario.getTokenConvite()).build();

		if (usuario.getPessoa() != null) {
			usuarioDTO.setPessoaDTO(PessoaConverter.toDTO(usuario.getPessoa()));
		}
		return usuarioDTO;
	}

	public static Usuario toEntity(UsuarioDTO usuarioDTO) {
		var usuario = Usuario.builder().id(usuarioDTO.getId()).username(usuarioDTO.getEmail())
				.senha(usuarioDTO.getPassword()).tipoUsuario(usuarioDTO.getTipoUsuario())
				.statusUsuario(usuarioDTO.getStatusUsuario()).tokenConvite(usuarioDTO.getTokenConvite())
				.googleSub(usuarioDTO.getGoogleSub()).build();

		if (usuarioDTO.getPessoaDTO() != null) {
			usuario.setPessoa(PessoaConverter.toEntity(usuarioDTO.getPessoaDTO()));
		}
		return usuario;
	}
}
