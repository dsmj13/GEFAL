package br.org.gefal.services.impl;

import java.util.Optional;
import java.util.UUID;

import br.org.gefal.configs.security.EncryptProvider;
import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.converters.PessoaConverter;
import br.org.gefal.models.converters.UsuarioConverter;
import br.org.gefal.models.dtos.UsuarioDTO;
import br.org.gefal.models.entities.Usuario;
import br.org.gefal.models.enums.StatusUsuario;
import br.org.gefal.models.enums.TipoUsuario;
import br.org.gefal.repositories.impl.UsuarioRepositoryImpl;
import br.org.gefal.services.PessoaService;
import br.org.gefal.services.UsuarioService;
import br.org.gefal.utils.ConstantsUtil.ResponseMessage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.NoResultException;


@ApplicationScoped
public class UsuarioServiceImpl implements UsuarioService {
	
	@Inject
	UsuarioRepositoryImpl usuarioRepositoryImpl;
	
	@Inject
	PessoaService pessoaService;

	@Override
	public UsuarioDTO buscarUsuarioPorEmail(String email) {
		try {
			return UsuarioConverter.toDTO(usuarioRepositoryImpl.buscarUsuarioPorEmail(email));
		} catch (NoResultException e) {
			return null;
		}
	}

	@Override
	public UsuarioDTO buscarUsuarioPorEmailOuCpfPessoa(String credenciais) {
	try {
		return UsuarioConverter.toDTO(usuarioRepositoryImpl.buscarUsuarioPorEmailOuCpfPessoa(credenciais));
	} catch (NoResultException e) {
		throw new GenericNegocioException(ResponseMessage.NO_RESULT.getCode(),
				ResponseMessage.NO_RESULT.getMessage(), e);
	}	

	}

	@Override
	public UsuarioDTO salvarUsuario(UsuarioDTO usuarioDTO) {
		Usuario usuario = UsuarioConverter.toEntity(usuarioDTO);
		if(usuario.getTipoUsuario().equals(TipoUsuario.FEIRANTE)) {
			String tokenConvite = UUID.randomUUID().toString();
			usuario.setStatusUsuario(StatusUsuario.PENDENTE);
			usuario.setTokenConvite(tokenConvite);
		}
		
		if(usuarioDTO.getPessoaDTO()!= null) {
			var pessoa = PessoaConverter.toEntity(usuarioDTO.getPessoaDTO());
			usuario.setPessoa(pessoa);
			pessoa.setUsuario(usuario);
		}
		return UsuarioConverter.toDTO(usuarioRepositoryImpl.salvar(usuario));
	}

	@Override
	public UsuarioDTO validarConvite(String token) {
		var opUsuario = usuarioRepositoryImpl.buscarUsuarioPorToken(token);
		
		Usuario usuario = opUsuario.orElseThrow((() -> new GenericNegocioException(ResponseMessage.NOT_FOUND.getCode(),
				ResponseMessage.NOT_FOUND.getMessage())));
		
		return UsuarioConverter.toDTO(usuario);
	}
	
	public void atualizar(Long id, UsuarioDTO usuarioDTO) {
		
		var opUsuario = Optional.ofNullable(usuarioRepositoryImpl.buscarPorId(id));

		var usuario = opUsuario.orElseThrow((() -> new GenericNegocioException(ResponseMessage.NOT_FOUND.getCode(),
				ResponseMessage.NOT_FOUND.getMessage())));
					
		usuario.setSenha(usuarioDTO.getPassword() != null ? EncryptProvider.encryptPassword(usuarioDTO.getPassword()) : null );
		usuario.setStatusUsuario(usuarioDTO.getStatusUsuario());
		usuario.setUsername(usuarioDTO.getEmail());
		usuarioRepositoryImpl.atualizar(usuario);
	}
	
}
