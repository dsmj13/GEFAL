package br.org.gefal.repositories.impl;

import br.org.gefal.models.entities.Alocacao;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AlocacaoRepositoryImpl extends GefalRepositoryImpl<Alocacao, Long>{

	public AlocacaoRepositoryImpl() {
		super(Alocacao.class);
	}

}
