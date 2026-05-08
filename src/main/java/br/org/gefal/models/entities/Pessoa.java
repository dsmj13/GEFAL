package br.org.gefal.models.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "PESSOA", schema = "GEFAL")
@SequenceGenerator(name = "seq-id-pessoa", sequenceName = "GEFALSQ_002_PESSOA", initialValue = 1, allocationSize = 1)
public class Pessoa implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq-id-pessoa")
	@Column(name="PESSOA_ID")
	private Long id;
	@Column(name="PESSOA_NOME", length = 100, nullable = false)
	private String nome;
	@Column(name="PESSOA_CPF_CNPJ", length = 14, nullable = false, unique = true)
	private String cpfCnpj;
	@Column(name="PESSOA_DT_NASCIMENTO")
	private LocalDateTime dataNascimento;
	@Column(name="PESSOA_TELEFONE", length = 15)
	private String telefone;
	@JoinColumn(name = "USUARIO_ID", referencedColumnName = "USUARIO_ID")
	@OneToOne
	private Usuario usuario;
	@OneToOne(mappedBy = "pessoa", targetEntity = Alocacao.class)
	private Alocacao alocacao;
	
}
