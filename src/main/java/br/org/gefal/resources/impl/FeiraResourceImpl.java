package br.org.gefal.resources.impl;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.dtos.FeiraDTO;
import br.org.gefal.resources.FeiraResouce;
import br.org.gefal.services.FeiraService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@RequestScoped
public class FeiraResourceImpl implements FeiraResouce {
	
	@Inject
	FeiraService feiraService;

	@Override
	public Response buscarFeiraPorId(Long id) throws GenericNegocioException {
		FeiraDTO feiraDTO = feiraService.consultarFeiraPorId(id);
		return Response.ok().entity(feiraDTO).build();
	}

	@Override
	public Response buscarfeiraPaginado(Long id, String nome, Integer page, Integer size, String sortField, String sortOrder) {
			try {
				var responseBody = feiraService.listarFeirasPaginadas(id, nome, page, size, sortField, sortOrder);
				return Response.ok(responseBody).build();
			} catch (Exception e) {
				return Response.serverError().entity(e).build();
			}
	}

	@Override
	public Response criarfeira(FeiraDTO feiraDTO) {
		try {
			FeiraDTO response = feiraService.criarFeira(feiraDTO);
			return Response.ok().entity(response).build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response atualizarFeira(Long id, FeiraDTO feiraDTO) {
		try {
			feiraService.atualizarFeira(id, feiraDTO);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response deletarFeira(Long id) {
		try {
			feiraService.deletarFeira(id);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response buscarFeirasPorNome(String nome) {
		try {
			var feirasDTO = feiraService.buscarFeirasContendoNome(nome);
			return Response.ok(feirasDTO).build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}	
	}

}
