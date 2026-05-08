package br.org.gefal.resources;

import java.util.Map;

import br.org.gefal.models.dtos.UsuarioDTO;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("v1/auth")
public interface AuthResource {

	@POST
	@Path("/token")
	public Response gerarToken(UsuarioDTO usuarioDTO);
	
	@POST
	@Path("/refresh_token")
	public Response atualizarToken(String refreshToken);
	
	@POST
	@Path("/google")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Response autenticarComGoogle(Map<String, String> body);
	
	@POST
	@Path("/cadastrar")
	public Response cadastrar(UsuarioDTO usuarioDTO);
	
	@GET
	@Path("/validar-convite")
	public Response validarConvite(@QueryParam("token") String token);
	
	@PUT
	@Path("/atualizar/{id}")
	public Response atualizar(@PathParam("id") Long id, UsuarioDTO usuarioDTO);
	
}
