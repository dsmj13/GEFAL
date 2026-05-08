package br.org.gefal.repositories.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import br.org.gefal.models.entities.Setor;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class SetorRepositoryImpl extends GefalRepositoryImpl<Setor, Long>{

	public SetorRepositoryImpl() {
		super(Setor.class);
	}

	
	private static final Set<String> CAMPOS_ORDENACAO = Set.of("id", "nome");

    public List<Setor> buscarPaginado(Long id, String nome, int pageIndex, int pageSize, String sortField, String sortOrder) {
        StringBuilder jpql = new StringBuilder("SELECT s FROM Setor s WHERE 1=1");
        Map<String, Object> parametros = new HashMap<>();

        if (id != null) {
            jpql.append(" AND s.id = :id");
            parametros.put("id", id);
        }
        if (nome != null && !nome.isBlank()) {
            jpql.append(" AND LOWER(s.nome) LIKE LOWER(:nome)");
            parametros.put("nome", "%" + nome + "%");
        }

        if (sortField != null && CAMPOS_ORDENACAO.contains(sortField)) {
            String direcao = "DESC".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
            jpql.append(" ORDER BY s.").append(sortField).append(" ").append(direcao);
        } else {
            jpql.append(" ORDER BY s.nome ASC");
        }

        TypedQuery<Setor> query = em.createQuery(jpql.toString(), Setor.class);
        parametros.forEach(query::setParameter);

        query.setFirstResult(pageIndex * pageSize);
        query.setMaxResults(pageSize);

        return query.getResultList();
    }

    public Long contarTotal(Long id, String nome) {
        StringBuilder jpql = new StringBuilder("SELECT COUNT(s) FROM Setor s WHERE 1=1");
        Map<String, Object> parametros = new HashMap<>();

        if (id != null) {
            jpql.append(" AND s.id = :id");
            parametros.put("id", id);
        }
        if (nome != null && !nome.isBlank()) {
            jpql.append(" AND LOWER(s.nome) LIKE LOWER(:nome)");
            parametros.put("nome", "%" + nome + "%");
        }

        TypedQuery<Long> query = em.createQuery(jpql.toString(), Long.class);
        parametros.forEach(query::setParameter);
        return query.getSingleResult();
    }
    
    public Optional<Setor> buscarPorIdComLotes(Long id) {
        return em.createQuery(
            "SELECT s FROM Setor s LEFT JOIN FETCH s.lotes WHERE s.id = :id", Setor.class)
            .setParameter("id", id)
            .getResultStream()
            .findFirst();
    }
    
    public List<Setor> buscarContendoNomeIdFeira(String nome, Long feiraId) {
        String jpql = "SELECT s FROM Setor s WHERE s.feira.id = :feiraId AND lower(s.nome) LIKE lower(:termo) " +
                      "ORDER BY s.nome ASC";

        return em.createQuery(jpql, Setor.class)
                 .setParameter("feiraId", feiraId)
                 .setParameter("termo", "%" + nome + "%")
                 .setMaxResults(10)
                 .getResultList();
    }
}
