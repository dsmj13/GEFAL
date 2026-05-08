package br.org.gefal.repositories.impl;

import java.util.List;

import br.org.gefal.repositories.GefalRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

public class GefalRepositoryImpl<T, X> implements GefalRepository<T, X> {

	@PersistenceContext
    protected EntityManager em;
    
    private  Class<T> clazz;

    public GefalRepositoryImpl(Class<T> clazz) {
        this.clazz = clazz;
    }

    @Override
    @Transactional
    public T salvar(T entidade) {
        em.persist(entidade);
        return entidade;
    }

    @Override
    @Transactional
    public T atualizar(T entidade) {
        return em.merge(entidade);
    }

    @Override
    @Transactional
    public void remover(T entidade) {
        em.remove(em.contains(entidade) ? entidade : em.merge(entidade));
    }

    @Override
    public T buscarPorId(X id) {
        return em.find(clazz, id);
    }

    @Override
    public List<T> listarTodos() {
        return em.createQuery("from " + clazz.getName(), clazz).getResultList();
    }

	public EntityManager getEntityManager() {
		return em;
	}

     
    
}
