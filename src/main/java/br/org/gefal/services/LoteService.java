package br.org.gefal.services;

import java.util.List;

import br.org.gefal.models.dtos.LoteDTO;
import br.org.gefal.models.dtos.PaginacaoDTO;

public interface LoteService {
	
	PaginacaoDTO<LoteDTO> buscarLotesPaginado(Long id, String numero, Long setorId, Integer page, Integer size, String sortField, String sortOrder);
	
	LoteDTO criarLote(LoteDTO loteDTO);
	
	void deletarLote(Long id);
	
	void atualizarLote(Long id, LoteDTO loteDTO);
	
	LoteDTO buscarLotePorId(Long id);
	
	List<LoteDTO> buscarPorNumeroIdSetor(String nome, Long setorId);

}
