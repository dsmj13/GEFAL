package br.org.gefal.resources.impl;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.dtos.AlocacaoDTO;
import br.org.gefal.models.dtos.PessoaDTO;
import br.org.gefal.resources.PessoaResource;
import br.org.gefal.services.PessoaService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;


@RequestScoped
public class PessoaResourceImpl implements PessoaResource {

	@Inject
	PessoaService pessoaService;

	@Override
	public Response buscarPessoaPorId(Long id) throws GenericNegocioException {
			PessoaDTO pessoaDto = pessoaService.buscarPessoaPorId(id);
			return Response.ok().entity(pessoaDto).build();
	}

	@Override
	public Response criarPessoa(PessoaDTO pessoa) {
		try {
			PessoaDTO pessoaDto = pessoaService.criarPessoa(pessoa);
			return Response.ok().entity(pessoaDto).build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response atualizarPessoa(Long id, PessoaDTO pessoa) {
		try {
			pessoaService.atualizarPessoa(id, pessoa);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response deletarPessoa(Long id) {
		try {
			pessoaService.deletarPessoa(id);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response buscarPessoaPaginado(Long id, String nome, String cpfCnpj, String dataNascimento, Integer page, Integer size, String sortField, String sortOrder) {
		try {
			var responseBody = pessoaService.buscarPessoaPaginado(id, nome, cpfCnpj, dataNascimento, page, size, cpfCnpj, dataNascimento);
			return Response.ok(responseBody).build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response alocarPessoa(AlocacaoDTO alocacaoDTO) {
		try {
			 alocacaoDTO = pessoaService.alocarPessoa(alocacaoDTO);
			return Response.ok().entity(alocacaoDTO).build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response removerAlocacao(Long id) {
		try {
			pessoaService.removerAlocacao(id);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

}
