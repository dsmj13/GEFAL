package br.org.gefal.repositories.impl;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import br.org.gefal.models.entities.Pessoa;
import br.org.gefal.models.enums.TipoUsuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class PessoaRepositoryImpl extends GefalRepositoryImpl<Pessoa, Long> {

	private static final Set<String> CAMPOS_ORDENACAO = Set.of("id", "nome", "cpfCnpj", "dataNascimento");

	public PessoaRepositoryImpl() {
		super(Pessoa.class);
	}

	public Pessoa buscarPessoaPorEmailOuCpf(String credencial) {

		StringBuilder stringBuilder = new StringBuilder(
				"SELECT a FROM Pessoa a WHERE a.email = :credencial OR a.cpfCnpj = :credencial");

		TypedQuery<Pessoa> query = getEntityManager().createQuery(stringBuilder.toString(), Pessoa.class);

		query.setParameter("credencial", credencial);

		return query.getSingleResult();
	}

	public Pessoa buscarPorEmail(String email) {

		StringBuilder stringBuilder = new StringBuilder("SELECT a FROM Pessoa a WHERE a.email = :email");

		TypedQuery<Pessoa> query = getEntityManager().createQuery(stringBuilder.toString(), Pessoa.class);

		query.setParameter("email", email);

		return query.getSingleResult();
	}

	public List<Pessoa> buscarPessoaPaginada(Long id, String nome, String cpfCnpj, LocalDateTime dataNascimento,
	        Integer pageIndex, Integer pageSize, String sortField, String sortOrder) {

	    StringBuilder jpql = new StringBuilder("SELECT DISTINCT p FROM Pessoa p  JOIN p.usuario u LEFT JOIN FETCH p.alocacao a LEFT JOIN FETCH a.lote l WHERE u.tipoUsuario = :tipoFeirante");
	    
	    Map<String, Object> parametros = new HashMap<>();

	    if (id != null) {
	        jpql.append(" AND p.id = :id");
	        parametros.put("id", id);
	    }
	    if (nome != null && !nome.isBlank()) {
	        jpql.append(" AND LOWER(p.nome) LIKE LOWER(:nome)");
	        parametros.put("nome", "%" + nome + "%");
	    }
	    if (cpfCnpj != null && !cpfCnpj.isBlank()) {
	        jpql.append(" AND p.cpfCnpj = :cpfCnpj");
	        parametros.put("cpfCnpj", cpfCnpj);
	    }
	    if (dataNascimento != null) {
	        jpql.append(" AND p.dataNascimento = :dataNascimento");
	        parametros.put("dataNascimento", dataNascimento);
	    }

	    if (sortField != null && CAMPOS_ORDENACAO.contains(sortField)) {
	        String direcao = "ASC".equalsIgnoreCase(sortOrder) ? "ASC" : "DESC";
	        jpql.append(" ORDER BY p.").append(sortField).append(" ").append(direcao);
	    } else {
	        jpql.append(" ORDER BY p.nome ASC");
	    }

	    TypedQuery<Pessoa> query = em.createQuery(jpql.toString(), Pessoa.class);
	    parametros.forEach(query::setParameter);
	    query.setParameter("tipoFeirante", TipoUsuario.FEIRANTE);
	    query.setFirstResult(pageIndex * pageSize);
	    query.setMaxResults(pageSize);

	    return query.getResultList();
	}

	public Long totalPessoaPagida(Long id, String nome, String cpfCnpj, LocalDateTime dataNascimento) {
		Map<String, Object> parametros = new HashMap<>();
		StringBuilder jpql = new StringBuilder("SELECT COUNT(p) FROM Pessoa p JOIN p.usuario u WHERE u.tipoUsuario = :tipoFeirante " );
		if (id != null) {
			jpql.append(" AND p.id = :id");
			parametros.put("id", id);
		}
		if (nome != null && !nome.isBlank()) {
			jpql.append(" AND LOWER(p.nome) LIKE LOWER(:nome)");
			parametros.put("nome", "%" + nome + "%");
		}
		if (cpfCnpj != null && !cpfCnpj.isBlank()) {
			jpql.append(" AND p.cpfCnpj = :cpfCnpj");
			parametros.put("cpfCnpj", cpfCnpj);
		}
		if (dataNascimento != null) {
			jpql.append(" AND p.dataNascimento = :dataNascimento");
			parametros.put("dataNascimento", dataNascimento);
		}

		TypedQuery<Long> query = em.createQuery(jpql.toString(), Long.class);
		query.setParameter("tipoFeirante", TipoUsuario.FEIRANTE);
		parametros.forEach(query::setParameter);
		return query.getSingleResult();
	}
}
