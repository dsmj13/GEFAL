package br.org.gefal.repositories.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import br.org.gefal.models.entities.Feira;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class FeiraRepositoryImpl extends GefalRepositoryImpl<Feira, Long> {
	
	private static final Set<String> CAMPOS_ORDENACAO = Set.of("id", "nome");

	public FeiraRepositoryImpl() {
		super(Feira.class);
	}

	public List<Feira> buscarPaginada(
            Long id, 
            String nome, 
            int pageIndex, 
            int pageSize, 
            String sortField, 
            String sortOrder) {

        StringBuilder jpql = new StringBuilder("SELECT f FROM Feira f WHERE 1=1");
        Map<String, Object> parametros = new HashMap<>();

        if (id != null) {
            jpql.append(" AND f.id = :id");
            parametros.put("id", id);
        }

        if (nome != null && !nome.isBlank()) {
            jpql.append(" AND LOWER(f.nome) LIKE LOWER(:nome)");
            parametros.put("nome", "%" + nome + "%");
        }

        if (sortField != null && CAMPOS_ORDENACAO.contains(sortField)) {
            String direcao = "DESC".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
            jpql.append(" ORDER BY f.").append(sortField).append(" ").append(direcao);
        } else {
            jpql.append(" ORDER BY f.id DESC"); 
        }

        TypedQuery<Feira> query = em.createQuery(jpql.toString(), Feira.class);
        parametros.forEach(query::setParameter);

        query.setFirstResult(pageIndex * pageSize);
        query.setMaxResults(pageSize);

        return query.getResultList();
    }

    public Long contarTotal(Long id, String nome) {
        StringBuilder jpql = new StringBuilder("SELECT COUNT(f) FROM Feira f WHERE 1=1");
        Map<String, Object> parametros = new HashMap<>();

        if (id != null) {
            jpql.append(" AND f.id = :id");
            parametros.put("id", id);
        }
        if (nome != null && !nome.isBlank()) {
            jpql.append(" AND LOWER(f.nome) LIKE LOWER(:nome)");
            parametros.put("nome", "%" + nome + "%");
        }

        TypedQuery<Long> query = em.createQuery(jpql.toString(), Long.class);
        parametros.forEach(query::setParameter);
        return query.getSingleResult();
    }
	
    public Optional<Feira> buscarPorIdComSetores(Long id) {
        return em.createQuery(
            "SELECT f FROM Feira f LEFT JOIN FETCH f.setores WHERE f.id = :id", Feira.class)
            .setParameter("id", id)
            .getResultStream()
            .findFirst();
    }
    
    public List<Feira> buscarPorNome(String nome) {
        String jpql = "SELECT f " +
                      "FROM Feira f " +
                      "WHERE lower(f.nome) LIKE lower(:termo) " +
                      "ORDER BY f.nome ASC";

        return em.createQuery(jpql, Feira.class)
                 .setParameter("termo", "%" + nome + "%")
                 .setMaxResults(10)
                 .getResultList();
    }

}
