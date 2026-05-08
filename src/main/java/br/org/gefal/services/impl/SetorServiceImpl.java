package br.org.gefal.services.impl;

import java.util.List;
import java.util.Optional;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.converters.SetorConverter;
import br.org.gefal.models.dtos.SetorDTO;
import br.org.gefal.models.entities.Feira;
import br.org.gefal.models.entities.Setor;
import br.org.gefal.repositories.impl.FeiraRepositoryImpl;
import br.org.gefal.repositories.impl.SetorRepositoryImpl;
import br.org.gefal.services.SetorService;
import br.org.gefal.utils.ConstantsUtil.ResponseMessage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


@ApplicationScoped
public class SetorServiceImpl implements SetorService {

	@Inject
	SetorRepositoryImpl setorRepository;
	
	@Inject
	FeiraRepositoryImpl feiraRepository;


	@Override
	public SetorDTO criarSetor(SetorDTO setorDTO) {
		Long idFeira = setorDTO.getFeiraDTO().getId();
		Feira feira = feiraRepository.buscarPorId(idFeira);
		Setor setor = SetorConverter.toEntity(setorDTO);
		setor.setFeira(feira);
		setor = setorRepository.salvar(setor);
		
		return SetorConverter.toDTO(setor);
	}

	@Override
	public void atualizar(Long id, SetorDTO setorDTO) {
		var opUSetor = Optional.ofNullable(setorRepository.buscarPorId(id));

		var setor = opUSetor.orElseThrow((() -> new GenericNegocioException(ResponseMessage.NOT_FOUND.getCode(),
				ResponseMessage.NOT_FOUND.getMessage())));
					
		setor.setCorIdentificacao(setorDTO.getCorIdentificacao());
		setor.setNome(setorDTO.getNome());
		setorRepository.atualizar(setor);
	}

	@Override
	public void deletar(Long id) {
		SetorDTO setorDTO= buscarSetorPorId(id);
		setorRepository.remover(SetorConverter.toEntity(setorDTO));
		
	}

	@Override
	public SetorDTO buscarSetorPorId(Long id) {
		Optional<Setor> opSetor = setorRepository.buscarPorIdComLotes(id);
		
		Setor setor = opSetor.orElseThrow(() -> new GenericNegocioException(ResponseMessage.NOT_FOUND.getCode(),
				ResponseMessage.NOT_FOUND.getMessage()));
		return SetorConverter.toDTO(setor);
	}

	@Override
	public List<SetorDTO> buscarContendoNomeIdFeira(String nome, Long feiraId) {
		try {
			List<Setor> setor = setorRepository.buscarContendoNomeIdFeira(nome, feiraId);
			return setor.stream().map(SetorConverter::toDTO).toList();
			
		} catch (Exception e) {
			throw new GenericNegocioException(ResponseMessage.INTERNAL_SERVER_ERROR.getCode(),
					ResponseMessage.INTERNAL_SERVER_ERROR.getMessage());
		}
	}
	
}
