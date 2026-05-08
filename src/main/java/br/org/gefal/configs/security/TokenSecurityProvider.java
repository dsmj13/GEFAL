package br.org.gefal.configs.security;

import java.util.UUID;

import br.org.gefal.models.dtos.UsuarioDTO;
import io.smallrye.jwt.build.Jwt;

public class TokenSecurityProvider {

	public static String gerarToken(UsuarioDTO usuarioDTO) {
		return Jwt.issuer("http://localhost:8080")
				.upn(usuarioDTO.getEmail())
				.groups(usuarioDTO.getGroups())
				.expiresIn(3600).sign();
	}
	
	public static String gerarRefreshToken(String login) {
		return Jwt.issuer("http://localhost:8080") 
                .upn(login)
                .claim("type", "refresh") 
                .claim("jti", UUID.randomUUID().toString())
                .expiresIn(604800)
                .sign();
	}
}
