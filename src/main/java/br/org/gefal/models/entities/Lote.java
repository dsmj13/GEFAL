package br.org.gefal.models.entities;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "LOTE", schema = "GEFAL")
@SequenceGenerator(name = "seq-id-lote", sequenceName = "GEFALSQ_004_LOTE", allocationSize = 1, initialValue = 1)
public class Lote implements Serializable {
	
	private static final long serialVersionUID = 2619260822816563592L;

	@Id
	@Column(name="LOTE_ID", nullable = false)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq-id-lote")
	private Long id;
	
	@Column(nullable = false, length = 20)
    private String numeroLote;

	@Column(name="LOTE_LARGURA", precision = 5, scale = 2)
    private BigDecimal largura;
    
	@Column(name="LOTE_COMPRIMENTO", precision = 5, scale = 2)
    private BigDecimal comprimento;

	@Column(name="LOTE_IC_ENERGIA")
    private Boolean temPontoEnergia;
    
	@Column(name="LOTE_IC_AGUA")
    private Boolean temPontoAgua;
	
	@ManyToOne
	@JoinColumn(name = "SETOR_ID", nullable = false)
	private Setor setor;
	
	@OneToOne(mappedBy = "lote", targetEntity = Alocacao.class)
	private Alocacao alocacao;
	
	
	
}
