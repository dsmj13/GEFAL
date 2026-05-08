package br.org.gefal.models.entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="FEIRA", schema = "GEFAL")
@Entity
@SequenceGenerator(name = "seq-id-feira", sequenceName = "GEFALSQ_003_FEIRA", initialValue = 1, allocationSize = 1)
public class Feira implements Serializable {
	
	private static final long serialVersionUID = 2903409114933511452L;
	
	@Id
	@Column(name="FEIRA_ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq-id-feira")
	private Long id;
	@Column(name="FEIRA_NOME", nullable = false, length = 100)
	private String nome;
	@Column(name="FEIRA_DT_EVENTO")
	private LocalDateTime dataEvento;
	@Column(name="FEIRA_PERMANENTE")
	private Integer feiraPermanente;
	@Column(name="FEIRA_CEP", length = 8)
	private String cep;
	@Column(name="FEIRA_ESTADO", length = 2)
	private String estado;
	@Column(name="FEIRA_CIDADE", length = 60)
	private String cidade;
	@Column(name="FEIRA_ENDERCO", length = 150)
	private String endereco;
	@Column(name="FEIRA_COMPLEMENTO", length = 100)
	private String complemento;
	@Column(name="FEIRA_NUMERO")
	private Integer numero;
	@OneToMany(mappedBy = "feira", fetch = FetchType.LAZY, targetEntity = Setor.class)
	private List<Setor> setores;

}
