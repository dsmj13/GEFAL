package br.org.gefal.models.entities;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Entity
@Table(name="SETOR", schema = "GEFAL")
@SequenceGenerator(name="seq-id-setor", sequenceName = "GEFALSQ_006_SETOR", initialValue = 1, allocationSize = 1)
public class Setor implements Serializable {
	
	private static final long serialVersionUID = 3190920521351718914L;

	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq-id-setor")
	@Column(name="SETOR_ID")
    private Long id;

    @Column(name="SETOR_NOME", nullable = false, length = 60)
    private String nome;

    @Column(name="SETOR_COR_IDENTF", length = 20)
    private String corIdentificacao;
    
    @OneToMany(mappedBy = "setor", targetEntity = Lote.class, fetch = FetchType.LAZY)
    private List<Lote> lotes;
    
    @ManyToOne
    @JoinColumn(name = "FEIRA_ID", referencedColumnName = "FEIRA_ID")
    private Feira feira;
    

}
