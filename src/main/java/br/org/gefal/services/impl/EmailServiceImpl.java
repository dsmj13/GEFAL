package br.org.gefal.services.impl;

import org.eclipse.microprofile.config.ConfigProvider;

import br.org.gefal.models.dtos.UsuarioDTO;
import br.org.gefal.services.EmailService;
import io.quarkus.mailer.MailTemplate;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EmailServiceImpl implements EmailService {
	

	private static final String ROTA_BASE = ConfigProvider.getConfig().getValue("gefal.client.host", String.class);

	@Inject
    MailTemplate convite;
	
	@Override
	public void enviarEmail(UsuarioDTO usuario) {
		var linkAtivacao = ROTA_BASE.concat("/").concat(usuario.getTokenConviete());
		convite
        .to(usuario.getEmail())
        .subject("Convite para Cadastro - GEFAL")
        .data("nome", usuario.getPessoaDTO().getNome())
        .data("link", linkAtivacao)
        .send()
        .subscribe().with(
            success -> System.out.println("Email enviado com sucesso!"),
            failure -> System.err.println("Erro ao enviar email: " + failure.getMessage())
        );

	}

}
