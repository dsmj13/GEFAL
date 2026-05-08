package br.org.gefal.resources;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.dtos.AlocacaoDTO;
import br.org.gefal.models.dtos.PessoaDTO;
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

@Path("v1/pessoas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface PessoaResource {

	@GET
	@Path("/{id}")
	public Response buscarPessoaPorId(@PathParam("id") Long id) throws GenericNegocioException;

	@GET
	public Response buscarPessoaPaginado(@QueryParam("id") Long id, @QueryParam("nome") String nome,
			@QueryParam("cpfCnpj") String cpfCnpj, @QueryParam("dataNascimento") String dataNascimento, @QueryParam("page") Integer page,
			@QueryParam("size") Integer size, @QueryParam("sortField") String sortField, @QueryParam("sortOrder") String sortOrder)
			throws GenericNegocioException;

	@POST
	public Response criarPessoa(PessoaDTO cliente);

	@PUT
	@Path("/{id}")
	public Response atualizarPessoa(@PathParam("id") Long id, PessoaDTO cliente);

	@DELETE
	@Path("/{id}")
	public Response deletarPessoa(@PathParam("id") Long id);
	
	@POST
	@Path("/alocar")
	public Response alocarPessoa(AlocacaoDTO alocacaoDTO);
	
	@DELETE
	@Path("remover-alocacao")
	public Response removerAlocacao(Long id);
}
