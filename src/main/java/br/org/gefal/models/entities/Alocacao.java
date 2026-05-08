package br.org.gefal.models.entities;

import java.io.Serializable;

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
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ALOCACAO", schema = "GEFAL")
@SequenceGenerator(name = "seq-id-alocacao", sequenceName = "GEFALSQ_005_ALOCACAO", initialValue = 1, allocationSize = 1)
public class Alocacao implements Serializable {
	
	private static final long serialVersionUID = 2695776233720098199L;

	@Id
	@Column(name = "ALOCACAO_ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq-id-alocacao")
	private Long id;
	
	@OneToOne
	@JoinColumn(name = "PESSOA_ID", nullable = false)
	private Pessoa pessoa;
	
	@OneToOne
	@JoinColumn(name = "LOTE_ID", nullable = false)
    private Lote lote;
	
}
