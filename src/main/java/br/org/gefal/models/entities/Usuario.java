package br.org.gefal.models.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import br.org.gefal.models.enums.StatusUsuario;
import br.org.gefal.models.enums.TipoUsuario;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "USUARIO", schema = "GEFAL")
@SequenceGenerator(name = "seq-id-usuario", sequenceName = "GEFALSQ_001_USUARIO", initialValue = 1, allocationSize = 1)
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq-id-usuario")
	@Column(name = "USUARIO_ID")
	private Long id;
	@Column(name = "USUARIO_USER", nullable = false, length = 100, unique = true)
	private String username;
	@Column(name = "USUARIO_SENHA", length = 255)
	private String senha;
	@Column(name = "USUARIO_TOKEN_CONVITE", length = 100)
	private String tokenConvite;
	@Column(name = "USUARIO_TiPO", nullable = false)
	@Enumerated(EnumType.ORDINAL)
	private TipoUsuario tipoUsuario;
	@CreationTimestamp
	@Builder.Default
	@Column(name = "PESSOA_DT_INCLUSAO")
	private LocalDateTime dataInclusao = LocalDateTime.now();
	@Column(name = "USUARIO_STATUS", nullable = false, columnDefinition = "int default 1")
	@Enumerated(EnumType.ORDINAL)
	private StatusUsuario statusUsuario;
	@Column(name = "USUARIO_GOOGLE_SUB", length = 50, unique = true)
	private String googleSub;
	@OneToOne(mappedBy = "usuario", targetEntity = Pessoa.class, cascade = CascadeType.ALL)
	private Pessoa pessoa;

}
