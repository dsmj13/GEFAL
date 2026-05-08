package br.org.gefal.resources;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.dtos.SetorDTO;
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

@Path("v1/setores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface SetorResource {

	
	@GET
	@Path("/{id}")
	public Response buscarSetorPorId(@PathParam("id") Long id) throws GenericNegocioException;

	@POST
	public Response criarSetor(SetorDTO feiraDTO);

	@PUT
	@Path("/{id}")
	public Response atualizarSetor(@PathParam("id") Long id, SetorDTO cliente);

	@DELETE
	@Path("/{id}")
	public Response deletarSetor(@PathParam("id") Long id);
	

	@GET
	@Path("/buscar-nome")
	public Response buscarsetorPorNomeIdFeira(@QueryParam("nome") String nome, @QueryParam("id-feira") Long idFeira);
}
