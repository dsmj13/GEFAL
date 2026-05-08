package br.org.gefal.repositories.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import br.org.gefal.models.entities.Lote;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;


@ApplicationScoped
public class LoteRepositoryImpl extends GefalRepositoryImpl<Lote, Long> {

	public LoteRepositoryImpl() {
		super(Lote.class);
	}
	
	private static final Set<String> CAMPOS_ORDENACAO = Set.of("id", "numeroLote");

    public List<Lote> buscarPaginado(Long id, String numeroLote, Long setorId, int page, int size, String sortField, String sortOrder) {
        StringBuilder jpql = new StringBuilder("SELECT l FROM Lote l LEFT JOIN FETCH l.setor WHERE 1=1");
        Map<String, Object> parametros = new HashMap<>();

        if (id != null) {
            jpql.append(" AND l.id = :id");
            parametros.put("id", id);
        }
        if (numeroLote != null && !numeroLote.isBlank()) {
            jpql.append(" AND l.numeroLote = :numeroLote");
            parametros.put("numeroLote", numeroLote);
        }
        if (setorId != null) {
            jpql.append(" AND l.setor.id = :setorId");
            parametros.put("setorId", setorId);
        }

        if (sortField != null && CAMPOS_ORDENACAO.contains(sortField)) {
            String direcao = "DESC".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
            jpql.append(" ORDER BY l.").append(sortField).append(" ").append(direcao);
        }

        TypedQuery<Lote> query = em.createQuery(jpql.toString(), Lote.class);
        parametros.forEach(query::setParameter);

        query.setFirstResult(page * size);
        query.setMaxResults(size);

        return query.getResultList();
    }

    public Long contarTotal(Long id, String numeroLote, Long setorId) {
        StringBuilder jpql = new StringBuilder("SELECT COUNT(l) FROM Lote l WHERE 1=1");
        Map<String, Object> parametros = new HashMap<>();

        if (id != null) { jpql.append(" AND l.id = :id"); parametros.put("id", id); }
        if (numeroLote != null) { jpql.append(" AND l.numeroLote = :numeroLote"); parametros.put("numeroLote", numeroLote); }
        if (setorId != null) { jpql.append(" AND l.setor.id = :setorId"); parametros.put("setorId", setorId); }

        TypedQuery<Long> query = em.createQuery(jpql.toString(), Long.class);
        parametros.forEach(query::setParameter);
        return query.getSingleResult();
    }

    public List<Lote> buscarPorNumeroIdSetor(String nome, Long setorId) {
        String jpql = "SELECT l FROM Lote l WHERE l.setor.id = :setorId AND numeroLote LIKE :termo ORDER BY l.numeroLote ASC";

        return em.createQuery(jpql, Lote.class)
                 .setParameter("setorId", setorId)
                 .setParameter("termo", "%" + nome + "%")
                 .setMaxResults(10)
                 .getResultList();
    }
}
