package br.org.gefal.resources;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.dtos.LoteDTO;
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

@Path("v1/lotes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface LoteResource {
	
	@GET
	@Path("/{id}")
	public Response buscarLotePorId(@PathParam("id") Long id) throws GenericNegocioException;

	@POST
	public Response criarLote(LoteDTO feiraDTO);

	@PUT
	@Path("/{id}")
	public Response atualizarLote(@PathParam("id") Long id, LoteDTO loteDTO);

	@DELETE
	@Path("/{id}")
	public Response deletarLote(@PathParam("id") Long id);
	
	@GET
	@Path("/buscar-numero")
	Response buscarPorNumeroIdSetor(@QueryParam("nome") String nome, @QueryParam("setor-id") Long setorId);

}
