package br.org.gefal.providers.validators;


import br.org.gefal.models.dtos.ErroDTO;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ConstraintValidationProvider implements ExceptionMapper<ConstraintViolationException>{

	@Override
	public Response toResponse(ConstraintViolationException exception) {
		final ErroDTO erro = new ErroDTO();
		exception.getConstraintViolations().forEach(constraitViolation -> {
			erro.setCodigo(400);
			erro.setMensagem(constraitViolation.getMessage());
		});
		return Response.status(Status.BAD_REQUEST).entity(erro).build();
	}

}
