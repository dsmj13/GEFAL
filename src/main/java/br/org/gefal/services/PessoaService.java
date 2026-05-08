package br.org.gefal.services;

import br.org.gefal.excepetions.GenericNegocioException;
import br.org.gefal.models.dtos.AlocacaoDTO;
import br.org.gefal.models.dtos.PaginacaoDTO;
import br.org.gefal.models.dtos.PessoaDTO;

public interface PessoaService {

	PessoaDTO buscarPessoaPorId(Long id) throws GenericNegocioException;

	PessoaDTO criarPessoa(PessoaDTO pessoaDTO);

	void atualizarPessoa(Long id, PessoaDTO pessoaDTO);

	void deletarPessoa(Long id);

	PessoaDTO buscarCredenciaisPessoa(String credencial);

	PessoaDTO buscarCredenciaisPorEmail(String email);

	PaginacaoDTO<PessoaDTO> buscarPessoaPaginado(Long id, String nome, String cpfCnpj, String dataNascimentoStr,
			Integer page, Integer size, String sortField, String sortOrder);

	AlocacaoDTO alocarPessoa(AlocacaoDTO alocacaoDTO);
	
	void removerAlocacao(Long id);
}
