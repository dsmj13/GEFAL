package br.org.gefal.models.converters;

import java.time.LocalDateTime;

import br.org.gefal.models.dtos.AlocacaoDTO;
import br.org.gefal.models.dtos.PessoaDTO;
import br.org.gefal.models.entities.Pessoa;

public class PessoaConverter {

	private PessoaConverter() {
	}

	public static PessoaDTO toDTO(Pessoa pessoa) {
		return PessoaDTO.builder().cpfCnpj(pessoa.getCpfCnpj()).dataNascimento(pessoa.getDataNascimento().toString())
				.id(pessoa.getId()).nome(pessoa.getNome()).telefone(pessoa.getTelefone()).alocacaoDTO(pessoa.getAlocacao() != null ? AlocacaoDTO.builder()
						.loteDTO(LoteConverter.toDTO(pessoa.getAlocacao().getLote())).build() : null).build();
	}

	public static Pessoa toEntity(PessoaDTO pessoaDTO) {
		return Pessoa.builder().cpfCnpj(pessoaDTO.getCpfCnpj())
				.dataNascimento(pessoaDTO.getDataNascimento() == null ? LocalDateTime.parse("1900-01-01T00:00:00") : LocalDateTime.parse(pessoaDTO.getDataNascimento())).nome(pessoaDTO.getNome())
				.telefone(pessoaDTO.getTelefone()).build();
	}

}
