package br.org.gefal.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.converters.FeiraConverter;
import br.org.gefal.models.converters.LoteConverter;
import br.org.gefal.models.dtos.FeiraDTO;
import br.org.gefal.models.dtos.PaginacaoDTO;
import br.org.gefal.models.entities.Feira;
import br.org.gefal.repositories.impl.FeiraRepositoryImpl;
import br.org.gefal.services.FeiraService;
import br.org.gefal.utils.ConstantsUtil.ResponseMessage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.PersistenceException;

@ApplicationScoped
public class FeiraServiceImpl implements FeiraService {

	@Inject
	FeiraRepositoryImpl feiraRepository;

	@Override
	public PaginacaoDTO<FeiraDTO> listarFeirasPaginadas(Long id, String nome, int page, int size, String sortField,
			String sortOrder) {

		List<Feira> feiras = feiraRepository.buscarPaginada(id, nome, page, size, sortField, sortOrder);

		List<FeiraDTO> feirasDTO = new ArrayList<>();

		feiras.forEach(feira -> feirasDTO.add(FeiraConverter.toDTO(feira)));

		Long total = feiraRepository.contarTotal(id, nome);

		return new PaginacaoDTO<>(page, size, total, feirasDTO);
	}

	@Override
	public FeiraDTO criarFeira(FeiraDTO feiraDTO) {

		try {
			Feira feira = FeiraConverter.toEntity(feiraDTO);
			return FeiraConverter.toDTO(feiraRepository.salvar(feira));
		} catch (PersistenceException e) {
			throw new GenericNegocioException(ResponseMessage.PERSISTENCE_ERROR.getCode(),
					String.format(ResponseMessage.PERSISTENCE_ERROR.getMessage(), feiraDTO.getNome()), e);

		}
	}

	@Override
	public void deletarFeira(Long id) {
		FeiraDTO feiraDTO = consultarFeiraPorId(id);
		feiraRepository.remover(FeiraConverter.toEntity(feiraDTO));
	}

	@Override
	public FeiraDTO consultarFeiraPorId(Long id) {
		Optional<Feira> opFeira = feiraRepository.buscarPorIdComSetores(id);

		var feira = opFeira.orElseThrow(() -> new GenericNegocioException(ResponseMessage.NOT_FOUND.getCode(),
				ResponseMessage.NOT_FOUND.getMessage()));

		return FeiraConverter.toDTO(feira);
	}

	@Override
	public void atualizarFeira(Long id, FeiraDTO feiraDTO) {
		var opFeira = Optional.ofNullable(feiraRepository.buscarPorId(id));

		var feira = opFeira.orElseThrow((() -> new GenericNegocioException(ResponseMessage.NOT_FOUND.getCode(),
				ResponseMessage.NOT_FOUND.getMessage())));
					
		feira = FeiraConverter.toEntity(feiraDTO);
		feira.setId(id);
		feiraRepository.atualizar(feira);

	}

	@Override
	public List<FeiraDTO> buscarFeirasContendoNome(String nome) {
		try {
			List<Feira> feiras = feiraRepository.buscarPorNome(nome);
			return feiras.stream().map(FeiraConverter::toDTO).toList();
			
		} catch (Exception e) {
			throw new GenericNegocioException(ResponseMessage.INTERNAL_SERVER_ERROR.getCode(),
					ResponseMessage.INTERNAL_SERVER_ERROR.getMessage());
		}

	}

}
