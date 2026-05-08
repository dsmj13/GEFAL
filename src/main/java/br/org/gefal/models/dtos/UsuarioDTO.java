package br.org.gefal.models.dtos;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.org.gefal.models.enums.StatusUsuario;
import br.org.gefal.models.enums.TipoUsuario;
import br.org.gefal.utils.ConstantsUtil;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Valid
public class UsuarioDTO {
	
	private Long id;
	@NotNull(message = ConstantsUtil.ConstraintsMessage.CREDENCIAL_OBRIGATORIO)
	private String email;
	@NotNull(message = ConstantsUtil.ConstraintsMessage.CREDENCIAL_OBRIGATORIO)
	private String password;
	private String tokenConvite;
	private TipoUsuario tipoUsuario;
	private StatusUsuario statusUsuario;
	@JsonIgnore
	private String tokenConviete;
	private Set<String> groups;
	@JsonProperty("pessoa")
	private PessoaDTO pessoaDTO;
	@JsonIgnore
	private String googleSub;
	

}
