package br.org.gefal.repositories.impl;

import java.util.Optional;

import br.org.gefal.models.entities.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class UsuarioRepositoryImpl extends GefalRepositoryImpl<Usuario, Long> {

	public UsuarioRepositoryImpl() {
		super(Usuario.class);
	}

	public Usuario buscarUsuarioPorEmailOuCpfPessoa(String credenciais) {
		StringBuilder stringBuilder = new StringBuilder(
				"SELECT a FROM Usuario a INNER JOIN a.pessoa b where a.username = :credenciais OR b.cpfCnpj = :credenciais");

		TypedQuery<Usuario> query = getEntityManager().createQuery(stringBuilder.toString(), Usuario.class);

		query.setParameter("credenciais", credenciais);

		return query.getSingleResult();
	}

	public Usuario buscarUsuarioPorEmail(String email) {
		StringBuilder stringBuilder = new StringBuilder(
				"SELECT a FROM Usuario a where a.username = :email");

		TypedQuery<Usuario> query = getEntityManager().createQuery(stringBuilder.toString(), Usuario.class);

		query.setParameter("email", email);

		return query.getSingleResult();
	}

	public Optional<Usuario> buscarUsuarioPorToken(String token) {
		return em.createQuery("SELECT u FROM Usuario u where u.tokenConvite = :token", Usuario.class)
				.setParameter("token", token).getResultStream().findFirst();
	}
}
