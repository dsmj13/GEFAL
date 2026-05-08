package br.org.gefal.utils;

public abstract class ConstantsUtil {
	private ConstantsUtil() {}
	
	public static class ConstraintsMessage {
		private ConstraintsMessage() {}
		
		public static final String CREDENCIAL_OBRIGATORIO = "O campo 'Credencial' é obrigatório e não pode ser nulo";
		public static final String PASSWORD_OBRIGATORIO = "O campo 'Password' é obrigatório e não pode ser nulo";
	}

	public static class DateFormat {
		private DateFormat() {
		}

		public static final String INTERNATIONAL = "dd-MM-yyyy HH:mm";
	}

	public enum ResponseMessage {

		NO_RESULT(204, "Nenhum resultado encontrado para essa solicitação"),
		PERSISTENCE_ERROR(400, "Não foi possível registrar. %s já existe"),
		NOT_FOUND(404, "Não foi encontrado nenhum recurso ou conteúdo"),
		NOT_AUTHENTICATED(401, "Credenciais incorretas ou usuário não autenticado"),
		INTERNAL_SERVER_ERROR(500, "Houve um erro interno. Por favor contate a equipe tecnica");

		private Integer code;
		private String message;

		ResponseMessage(Integer code, String message) {
			this.code = code;
			this.message = message;
		}

		public Integer getCode() {
			return code;
		}

		public String getMessage() {
			return message;
		}

	}

}
