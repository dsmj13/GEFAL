package br.org.gefal.excepetions;

public class GenericNegocioException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	private final Integer statusCode;
	
	public GenericNegocioException(Integer statusCode, String message) {
		super(message); 
		this.statusCode = statusCode;
	}
	
	public GenericNegocioException(Integer statusCode, String message, Throwable e) {
		super(message, e);
		this.statusCode = statusCode;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getStatusCode() {
		return statusCode;
	}

}
