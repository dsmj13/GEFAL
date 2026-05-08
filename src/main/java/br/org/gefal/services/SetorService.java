package br.org.gefal.services;

import java.util.List;

import br.org.gefal.models.dtos.SetorDTO;

public interface SetorService {

	
	SetorDTO criarSetor(SetorDTO setorDTO);

	void atualizar(Long id, SetorDTO setorDTO);
	
	void deletar(Long id);
	
	SetorDTO buscarSetorPorId(Long id);
	
	List<SetorDTO> buscarContendoNomeIdFeira(String nome, Long feiraId) ;
}
