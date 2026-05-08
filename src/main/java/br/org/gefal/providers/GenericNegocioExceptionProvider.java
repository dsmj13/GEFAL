package br.org.gefal.providers;

import br.org.gefal.excepetions.GenericNegocioException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class GenericNegocioExceptionProvider implements ExceptionMapper<GenericNegocioException>{

	@Override
	public Response toResponse(GenericNegocioException exception) {
		return Response.status(exception.getStatusCode()).entity(exception.getMessage()).build();
	}

}

