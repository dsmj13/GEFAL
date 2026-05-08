import { formatDate } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { Pessoa } from 'src/app/model/pessoa';
import { Usuario } from 'src/app/model/usuario';
import { AuthService } from 'src/app/shared/services/auth.service';
import { NotificacaoService } from 'src/app/shared/services/notificacao.service';
import { PessoaService } from 'src/app/shared/services/pessoa.service';

@Component({
    selector: 'app-criar-organizador',
    templateUrl: './criar-organizador.component.html',
    styleUrls: ['./criar-organizador.component.scss']
})
export class CriarOrganizadorComponent implements OnInit {

    ocultar: Boolean = false;

    pessoa: Pessoa = new Object as Pessoa;
    usuario: Usuario = new Object as Usuario;

    dadosPessoaisForm: FormGroup = this.formBuilder.group({
        nome: new FormControl('', [Validators.required]),
        cpfCnpj: new FormControl('', [Validators.required]),
        telefone: new FormControl('', [Validators.required]),
        dtNascimento: new FormControl('', [Validators.required]),
        username: new FormControl('', [Validators.required]),
        senha: new FormControl('', [Validators.required])
    });

    constructor(private formBuilder: FormBuilder,
        private notificacaoService: NotificacaoService,
        private authService: AuthService,
        private router: Router
    ) { }

    ngOnInit(): void {
    }


    mostrarSenha() {
        this.ocultar = !this.ocultar;
    }

    SalvarDadosPessoa(): void {
        if (this.dadosPessoaisForm.valid) {
            this.usuario.email = this.dadosPessoaisForm.controls['username'].value;
            this.usuario.tipoUsuario = 1;
            this.pessoa = this.dadosPessoaisForm.getRawValue();
            const rawDate = this.dadosPessoaisForm.controls['dtNascimento'].value;
            const dataNascimento = formatDate(rawDate, "yyyy-MM-dd'T'HH:mm:ss", 'pt-BR');
            this.pessoa.dataNascimento = dataNascimento;
            this.usuario.pessoa = this.pessoa;
            this.usuario.statusUsuario = 1;
            this.usuario.password = this.dadosPessoaisForm.controls['senha'].value;
            this.authService.cadastrar(this.usuario).subscribe({
                next: (response) => {
                    this.notificacaoService.success("Cadastro realizado com sucesso. Você está sendo redirecionado para o Inicio");
                    this.pessoa.id = response.id;
                    this.authService.autenticar(this.usuario).subscribe({
                        next: (response) => {
                            sessionStorage.setItem("session", JSON.stringify(response));
                            this.router.navigate(['/inicio']);
                        },
                        error: (err) => { },
                        complete: () => { }
                    });
                }
            });
        }
    }
}
