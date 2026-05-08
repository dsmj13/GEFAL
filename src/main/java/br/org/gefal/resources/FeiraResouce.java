package br.org.gefal.resources;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.dtos.FeiraDTO;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("v1/feiras")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface FeiraResouce {

	@GET
	@Path("/{id}")
	public Response buscarFeiraPorId(@PathParam("id") Long id) throws GenericNegocioException;

	@GET
	public Response buscarfeiraPaginado(@QueryParam("id") Long id, @QueryParam("nome") String nome,
			@QueryParam("page") Integer page, @QueryParam("size") Integer size,
			@QueryParam("sortField") String sortField, @QueryParam("sortOrder") String sortOrder)
			throws GenericNegocioException;

	@POST
	public Response criarfeira(FeiraDTO feiraDTO);

	@PUT
	@Path("/{id}")
	public Response atualizarFeira(@PathParam("id") Long id, FeiraDTO cliente);

	@DELETE
	@Path("/{id}")
	public Response deletarFeira(@PathParam("id") Long id);
	
	@GET
	@Path("/buscar-nome")
	public Response buscarFeirasPorNome(@QueryParam("nome") String nome);
}
