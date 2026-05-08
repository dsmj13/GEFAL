package br.org.gefal.services;

import java.util.List;

import br.org.gefal.models.dtos.FeiraDTO;
import br.org.gefal.models.dtos.PaginacaoDTO;

public interface FeiraService {

	FeiraDTO criarFeira(FeiraDTO feiraDTO);
	
	void deletarFeira(Long id);
	
	FeiraDTO consultarFeiraPorId(Long id);
	
	void atualizarFeira(Long id, FeiraDTO feiraDTO);
	
	PaginacaoDTO<FeiraDTO> listarFeirasPaginadas(Long id, String nome, int page, int size, String sortField,
			String sortOrder);

	List<FeiraDTO> buscarFeirasContendoNome(String nome);
}
