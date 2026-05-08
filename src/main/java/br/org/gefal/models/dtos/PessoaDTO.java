package br.org.gefal.models.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.org.gefal.models.enums.TipoUsuario;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Valid
public class PessoaDTO {
	
	private Long id;
	@NotNull(message = "O nome da pessoa juridica ou fisica é obrigatório")
	private String nome;
	@NotNull(message = "É preciso informar o CPF ou CNPJ")
	private String cpfCnpj;
	private String dataNascimento;
	private String telefone;
	private TipoUsuario tipoUsuario;
	private Boolean acessoValidado;
	private UsuarioDTO usuarioDTO;
	@JsonProperty("alocacao")
	private AlocacaoDTO alocacaoDTO;
	
	
}
