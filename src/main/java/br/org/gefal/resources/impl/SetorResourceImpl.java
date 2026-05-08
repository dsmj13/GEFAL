package br.org.gefal.resources.impl;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.dtos.SetorDTO;
import br.org.gefal.resources.SetorResource;
import br.org.gefal.services.SetorService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@RequestScoped
public class SetorResourceImpl implements SetorResource {
	
	@Inject
	SetorService setorService;

	@Override
	public Response buscarSetorPorId(Long id) throws GenericNegocioException {
		try {
			var response = setorService.buscarSetorPorId(id);
			return Response.ok(response).build();
		} catch (Exception e) {
			return Response.serverError().entity(e.getMessage()).build();
		}
	}

	@Override
	public Response criarSetor(SetorDTO setorDTO) {
		try {
			var response = setorService.criarSetor(setorDTO);
			return Response.ok(response).build();
		} catch (Exception e) {
			return Response.serverError().entity(e.getMessage()).build();
		}
	}

	@Override
	public Response atualizarSetor(Long id, SetorDTO setorDTO) {
		try {
			setorService.atualizar(id, setorDTO);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response deletarSetor(Long id) {
		try {
			setorService.deletar(id);
			return Response.noContent().build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}
	}

	@Override
	public Response buscarsetorPorNomeIdFeira(String nome,Long idFeira) {
		try {
			var setorDTO = setorService.buscarContendoNomeIdFeira(nome, idFeira);
			return Response.ok(setorDTO).build();
		} catch (Exception e) {
			return Response.serverError().entity(e).build();
		}	
	}

}
