package br.org.gefal.services.impl;

import java.util.List;
import java.util.Optional;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.converters.LoteConverter;
import br.org.gefal.models.dtos.LoteDTO;
import br.org.gefal.models.dtos.PaginacaoDTO;
import br.org.gefal.models.entities.Lote;
import br.org.gefal.models.entities.Setor;
import br.org.gefal.repositories.impl.LoteRepositoryImpl;
import br.org.gefal.repositories.impl.SetorRepositoryImpl;
import br.org.gefal.services.LoteService;
import br.org.gefal.utils.ConstantsUtil.ResponseMessage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class LoteServiceImpl implements LoteService {

	@Inject
	LoteRepositoryImpl loteRepository;
	
	@Inject
	SetorRepositoryImpl setorRepository;
	
	@Override
	public PaginacaoDTO<LoteDTO> buscarLotesPaginado(Long id, String numero, Long setorId, Integer page, Integer size,
			String sortField, String sortOrder) {

		var lotes = loteRepository.buscarPaginado(id, numero, setorId, page, size, sortField, sortOrder);
        var total = loteRepository.contarTotal(id, numero, setorId);

        var lotesDTO = lotes.stream().map(LoteConverter::toDTO).toList();

        return new PaginacaoDTO<>(page, size, total, lotesDTO);
    }

	@Override
	public LoteDTO criarLote(LoteDTO loteDTO) {
		Long idSetor = loteDTO.getSetorDTO().getId();
		Setor setor = setorRepository.buscarPorId(idSetor);
		Lote lote = LoteConverter.toEntity(loteDTO);
		lote.setSetor(setor);
		lote = loteRepository.salvar(lote);

		return LoteConverter.toDTO(lote);
	}

	@Override
	public void deletarLote(Long id) {
		LoteDTO loteDTO = buscarLotePorId(id);
		loteRepository.remover(LoteConverter.toEntity(loteDTO));
	}

	@Override
	public void atualizarLote(Long id, LoteDTO loteDTO) {
		var opLote = Optional.ofNullable(loteRepository.buscarPorId(id));

		var lote = opLote.orElseThrow((() -> new GenericNegocioException(ResponseMessage.NOT_FOUND.getCode(),
				ResponseMessage.NOT_FOUND.getMessage())));
					
		lote.setComprimento(loteDTO.getComprimento());
		lote.setNumeroLote(loteDTO.getNumeroLote());
		lote.setLargura(loteDTO.getLargura());
		lote.setTemPontoAgua(loteDTO.getTemPontoAgua());
		lote.setTemPontoEnergia(loteDTO.getTemPontoEnergia());
		loteRepository.atualizar(lote);

	}

	@Override
	public LoteDTO buscarLotePorId(Long id) {
		Optional<Lote> opLote = Optional.ofNullable(loteRepository.buscarPorId(id));
		if (opLote.isEmpty()) {
			throw new GenericNegocioException(ResponseMessage.NO_RESULT.getCode(),
					ResponseMessage.NO_RESULT.getMessage());
		}
		return LoteConverter.toDTO(opLote.get());
	}

	@Override
	public List<LoteDTO> buscarPorNumeroIdSetor(String nome, Long setorId) {
		try {
			List<Lote> lote = loteRepository.buscarPorNumeroIdSetor(nome, setorId);
			return lote.stream().map(LoteConverter::toDTO).toList();
			
		} catch (Exception e) {
			throw new GenericNegocioException(ResponseMessage.INTERNAL_SERVER_ERROR.getCode(),
					ResponseMessage.INTERNAL_SERVER_ERROR.getMessage());
		}
	}

}
