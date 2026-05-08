package br.org.gefal.services.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.converters.LoteConverter;
import br.org.gefal.models.converters.PessoaConverter;
import br.org.gefal.models.dtos.AlocacaoDTO;
import br.org.gefal.models.dtos.PaginacaoDTO;
import br.org.gefal.models.dtos.PessoaDTO;
import br.org.gefal.models.entities.Alocacao;
import br.org.gefal.models.entities.Lote;
import br.org.gefal.models.entities.Pessoa;
import br.org.gefal.repositories.impl.AlocacaoRepositoryImpl;
import br.org.gefal.repositories.impl.LoteRepositoryImpl;
import br.org.gefal.repositories.impl.PessoaRepositoryImpl;
import br.org.gefal.services.PessoaService;
import br.org.gefal.utils.ConstantsUtil.ResponseMessage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PessoaServiceImpl implements PessoaService {

	@Inject
	PessoaRepositoryImpl pessoaRepositoryImpl;
	
	@Inject
	AlocacaoRepositoryImpl alocacaoRepository;
	
	@Inject
	LoteRepositoryImpl loteRepository;

	@Override
	public PessoaDTO buscarPessoaPorId(Long id) throws GenericNegocioException {
		Optional<Pessoa> oPessoa = Optional.ofNullable(pessoaRepositoryImpl.buscarPorId(id));
		if (oPessoa.isEmpty()) {
			throw new GenericNegocioException(ResponseMessage.NO_RESULT.getCode(),
					ResponseMessage.NO_RESULT.getMessage());
		}
		return PessoaConverter.toDTO(oPessoa.get());
	}

	@Override
	@Transactional
	public PessoaDTO criarPessoa(PessoaDTO pessoaDTO) {
		Pessoa pessoa = null;
		try {
			pessoa = pessoaRepositoryImpl.salvar(PessoaConverter.toEntity(pessoaDTO));
			return PessoaConverter.toDTO(pessoa);
		} catch (PersistenceException e) {
			throw new GenericNegocioException(ResponseMessage.PERSISTENCE_ERROR.getCode(),
					String.format(ResponseMessage.PERSISTENCE_ERROR.getMessage(), pessoaDTO.getCpfCnpj()), e);
		}
	}

	@Override
	public void atualizarPessoa(Long id, PessoaDTO pessoaDTO) {
		Optional<Pessoa> oPessoa = Optional.ofNullable(pessoaRepositoryImpl.buscarPorId(id));
		oPessoa.ifPresentOrElse(pessoa -> {
			pessoa.setDataNascimento(LocalDateTime.parse(pessoaDTO.getDataNascimento()));
			pessoa.setNome(pessoaDTO.getNome());
			pessoaRepositoryImpl.atualizar(pessoa);
			}, () -> {
			throw new GenericNegocioException(ResponseMessage.NOT_FOUND.getCode(),
					ResponseMessage.NOT_FOUND.getMessage());
		});
	}

	@Override
	public void deletarPessoa(Long id) {
		Pessoa pessoa = pessoaRepositoryImpl.buscarPorId(id);
		pessoaRepositoryImpl.remover(pessoa);
	}

	@Override
	public PessoaDTO buscarCredenciaisPessoa(String credencial) {
		try {
			Pessoa pessoa = pessoaRepositoryImpl.buscarPessoaPorEmailOuCpf(credencial);
			return PessoaConverter.toDTO(pessoa);
		} catch (NoResultException e) {
			throw new GenericNegocioException(ResponseMessage.NO_RESULT.getCode(),
					ResponseMessage.NO_RESULT.getMessage(), e);
		}
	}

	@Override
	public PessoaDTO buscarCredenciaisPorEmail(String email) {
		try {
			Pessoa pessoa = pessoaRepositoryImpl.buscarPorEmail(email);
			return PessoaConverter.toDTO(pessoa);
		} catch (NoResultException e) {
			return null;
		}
	}

	@Override
	public PaginacaoDTO<PessoaDTO> buscarPessoaPaginado(Long id, String nome, String cpfCnpj, String dataNascimentoStr,
			Integer page, Integer size, String sortField, String sortOrder) {
		LocalDateTime dataNascimento = null;
		try {
			if (dataNascimentoStr != null) {
				dataNascimento = LocalDateTime.parse(dataNascimentoStr);
			}

			List<Pessoa> pessoas = pessoaRepositoryImpl.buscarPessoaPaginada(id, nome, cpfCnpj, dataNascimento, page, size,
					sortField, sortOrder);
			Long totalItens = pessoaRepositoryImpl.totalPessoaPagida(id, nome, cpfCnpj, dataNascimento);

			List<PessoaDTO> pessoaDTOs = new ArrayList<>();

			pessoas.forEach(pessoa -> pessoaDTOs.add(PessoaConverter.toDTO(pessoa)));

			return new PaginacaoDTO<>(page, size, totalItens, pessoaDTOs);
		} catch (Exception e) {
			throw new GenericNegocioException(500, "Erro interno");
		}
	}

	@Override
	public AlocacaoDTO alocarPessoa(AlocacaoDTO alocacaoDTO) {
		Pessoa pessoa = pessoaRepositoryImpl.buscarPorId(alocacaoDTO.getPessoaDTO().getId());
		Lote lote = loteRepository.buscarPorId(alocacaoDTO.getLoteDTO().getId());
		
		Alocacao alocacao = Alocacao.builder().pessoa(pessoa).lote(lote).build();
		alocacao = alocacaoRepository.salvar(alocacao);
		pessoa.setAlocacao(alocacao);
		lote.setAlocacao(alocacao);
		
		alocacaoDTO.setId(alocacao.getId());
		alocacaoDTO.setPessoaDTO(PessoaConverter.toDTO(pessoa));
		alocacaoDTO.setLoteDTO(LoteConverter.toDTO(lote));
		return alocacaoDTO;
	}

	@Override
	public void removerAlocacao(Long id) {
		Alocacao alocacao = alocacaoRepository.buscarPorId(id);
		alocacaoRepository.remover(alocacao);
		
	}

}
