package br.org.gefal.repositories;

import java.util.List;

public interface GefalRepository<T, X> {

	T salvar(T entidade);

	T atualizar(T entidade);

	void remover(T entidade);

	T buscarPorId(X id);

	List<T> listarTodos();
}
