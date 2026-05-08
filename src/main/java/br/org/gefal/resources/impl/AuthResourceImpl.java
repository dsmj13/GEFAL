package br.org.gefal.resources.impl;

import java.util.Collections;
import java.util.Map;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;

import br.org.gefal.configs.security.EncryptProvider;
import br.org.gefal.configs.security.TokenSecurityProvider;
import br.org.gefal.models.dtos.ErroDTO;
import br.org.gefal.models.dtos.ResponseTokenDTO;
import br.org.gefal.models.dtos.UsuarioDTO;
import br.org.gefal.models.enums.StatusUsuario;
import br.org.gefal.models.enums.TipoUsuario;
import br.org.gefal.resources.AuthResource;
import br.org.gefal.services.EmailService;
import br.org.gefal.services.PessoaService;
import br.org.gefal.services.UsuarioService;
import br.org.gefal.utils.ConstantsUtil;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@RequestScoped
public class AuthResourceImpl implements AuthResource {

	@Inject
	PessoaService pessoaService;

	@Inject
	UsuarioService usuarioService;
	
	@Inject
	EmailService emailService;

	@Override
	public Response gerarToken(UsuarioDTO usuarioDTO) {

		var userDTO = usuarioService.buscarUsuarioPorEmail(usuarioDTO.getEmail());

		if (userDTO != null && !EncryptProvider.matchPassword(usuarioDTO.getPassword(), userDTO.getPassword())) {
			ErroDTO erroDTO = new ErroDTO();
			erroDTO.setCodigo(ConstantsUtil.ResponseMessage.NOT_AUTHENTICATED.getCode());
			erroDTO.setMensagem(ConstantsUtil.ResponseMessage.NOT_AUTHENTICATED.getMessage());
			return Response.status(ConstantsUtil.ResponseMessage.NOT_AUTHENTICATED.getCode()).entity(erroDTO).build();
		}


		String token = TokenSecurityProvider.gerarToken(userDTO);
		String refreshToken = TokenSecurityProvider.gerarRefreshToken(userDTO.getEmail());

		var resposta = new ResponseTokenDTO(token, refreshToken, 3600);
		return Response.ok(resposta).build();
	}

	@Override
	public Response atualizarToken(String refreshToken) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Response autenticarComGoogle(Map<String, String> body) {

		String tokenString = body.get("token");

		GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(new NetHttpTransport(), new GsonFactory())
				.setAudience(Collections
						.singletonList("697654316888-3mc9m0i4hntdqpgj15vchvftj4ch5s3d.apps.googleusercontent.com"))
				.build();

		try {
			GoogleIdToken idToken = verifier.verify(tokenString);
			if (idToken != null) {
				GoogleIdToken.Payload payload = idToken.getPayload();
				String email = payload.getEmail();
				

				UsuarioDTO usuarioDTO = usuarioService.buscarUsuarioPorEmail(email);

				if (usuarioDTO == null) {
					usuarioDTO = UsuarioDTO.builder().email(email).tipoUsuario(TipoUsuario.ORGANIZADOR)
							.statusUsuario(StatusUsuario.ATIVO).googleSub(payload.getSubject()).build();
					usuarioDTO = usuarioService.salvarUsuario(usuarioDTO);
				}

				String token = TokenSecurityProvider.gerarToken(usuarioDTO);
				String refreshToken = TokenSecurityProvider.gerarRefreshToken(usuarioDTO.getEmail());

				var resposta = new ResponseTokenDTO(token, refreshToken, 3600);
				return Response.ok(resposta).build();
			}
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
		}

		return Response.status(Response.Status.UNAUTHORIZED).build();
	}

	@Override
	public Response cadastrar(UsuarioDTO usuarioDTO) {
		if(usuarioDTO.getPassword()!= null) {
			usuarioDTO.setPassword((EncryptProvider.encryptPassword(usuarioDTO.getPassword())));
		}
		var response = usuarioService.salvarUsuario(usuarioDTO);
		if(response.getStatusUsuario().equals(StatusUsuario.PENDENTE)) {
			emailService.enviarEmail(response);
		}
		return Response.ok(response).build();
	}

	@Override
	public Response validarConvite(String token) {
		var response = usuarioService.validarConvite(token);
		return Response.ok(response).build();	}

	@Override
	public Response atualizar(Long id, UsuarioDTO usuarioDTO) {
		try {
			this.usuarioService.atualizar(id, usuarioDTO);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
		}
		
	}

}
