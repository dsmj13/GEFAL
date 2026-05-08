package br.org.gefal.resources.impl;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.dtos.LoteDTO;
import br.org.gefal.resources.LoteResource;
import br.org.gefal.services.LoteService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@RequestScoped
public class LoteResourceImpl implements LoteResource {
	
	@Inject
	LoteService loteService;

	@Override
	public Response buscarLotePorId(Long id) throws GenericNegocioException {
		try {
			var response = loteService.buscarLotePorId(id);
			return Response.ok(response).build();
		} catch (Exception e) {
			return Response.serverError().entity(e.getMessage()).build();
		}
	}

	@Override
	public Response criarLote(LoteDTO feiraDTO) {

		try {
			var response = loteService.criarLote(feiraDTO);
			return Response.ok(response).build();
		} catch (Exception e) {
			return Response.serverError().entity(e.getMessage()).build();
		}
	}

	@Override
	public Response atualizarLote(Long id, LoteDTO loteDTO) {
		try {
			loteService.atualizarLote(id, loteDTO);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response deletarLote(Long id) {
		try {
			loteService.deletarLote(id);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response buscarPorNumeroIdSetor(String nome, Long setorId) {
		try {
			var setorDTO = loteService.buscarPorNumeroIdSetor(nome, setorId);
			return Response.ok(setorDTO).build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}	
	}

}
