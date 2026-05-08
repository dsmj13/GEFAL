import { formatDate, Location } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Pessoa } from 'src/app/model/pessoa';
import { Usuario } from 'src/app/model/usuario';
import { DocumentoValidator } from 'src/app/shared/directives/cpf-valid.directive';
import { AuthService } from 'src/app/shared/services/auth.service';
import { NotificacaoService } from 'src/app/shared/services/notificacao.service';
import { PessoaService } from 'src/app/shared/services/pessoa.service';

@Component({
    selector: 'app-cadastrar-pessoa',
    templateUrl: './cadastrar-pessoa.component.html',
    styleUrls: ['./cadastrar-pessoa.component.scss']
})
export class CadastrarPessoaComponent implements OnInit {

    pessoa: Pessoa = new Object as Pessoa;
    usuario: Usuario = new Object as Usuario;
    isEdit: Boolean = false;


    dadosPessoaisForm: FormGroup = this.formBuilder.group({
        nome: new FormControl('', [Validators.required]),
        cpfCnpj: new FormControl('', [Validators.required, DocumentoValidator.validate]),
        telefone: new FormControl('', [Validators.required]),
        dtNascimento: new FormControl('', [Validators.required]),
        email: new FormControl('', [Validators.required]),
    });



    constructor(private formBuilder: FormBuilder,
        private authService: AuthService,
        private route: ActivatedRoute,
        private router: Router,
        private notificacaoService: NotificacaoService,
        private pessoaService: PessoaService,
        private location: Location
    ) { }

    ngOnInit(): void {
        this.route.url.subscribe(url => {
            this.isEdit = url.some(segment => segment.path === 'editar');

            if (this.isEdit) {
                const IdPessoa = Number(this.route.snapshot.paramMap.get('idPessoa'));
                this.carregarDadosPessoa(IdPessoa);
            }
        });
    }

    SalvarDadosPessoa(): void {
        if (this.dadosPessoaisForm.valid) {
            this.usuario.email = this.dadosPessoaisForm.controls['email'].value;
            this.usuario.tipoUsuario = 2;
            this.pessoa.nome = this.dadosPessoaisForm.controls['nome'].value;
            this.pessoa.cpfCnpj = this.dadosPessoaisForm.controls['cpfCnpj'].value;
            const rawDate = this.dadosPessoaisForm.controls['dtNascimento'].value;
            const dataNascimento = formatDate(rawDate, "yyyy-MM-dd'T'HH:mm:ss", 'pt-BR');
            this.pessoa.dataNascimento = dataNascimento;
            this.pessoa.telefone = this.dadosPessoaisForm.controls['telefone'].value;
            this.usuario.pessoa = this.pessoa;

            this.authService.cadastrar(this.usuario).subscribe({
                next: (response) => {
                    this.notificacaoService.success("Cadastro realizado com sucesso. O Feirante receberá um convite por email");
                    this.pessoa.id = response.id;
                    this.dadosPessoaisForm.reset();
                    this.router.navigate(['/feirantes/listar']);
                }
            });
        }
    }


    acaoButton() {
        if (this.isEdit) {
            this.editarDadosPessoa();
        } else {
            this.SalvarDadosPessoa();
        }

    }


    editarDadosPessoa(): void {
        if (this.dadosPessoaisForm.valid) {
            this.pessoa.nome = this.dadosPessoaisForm.controls['nome'].value;
            this.pessoa.cpfCnpj = this.dadosPessoaisForm.controls['cpfCnpj'].value;
            const rawDate = this.dadosPessoaisForm.controls['dtNascimento'].value;
            const dataNascimento = formatDate(rawDate, "yyyy-MM-dd'T'HH:mm:ss", 'pt-BR');
            this.pessoa.dataNascimento = dataNascimento;
            this.pessoa.telefone = this.dadosPessoaisForm.controls['telefone'].value;
            this.pessoaService.atualizar(this.pessoa).subscribe({
                next: (response) => {
                    this.notificacaoService.success("Cadastro atualizado com sucesso.");
                    this.router.navigate(['/feirantes/listar']);
                }
            });
        }
    }


    cancelar(): void {
    this.location.back();
  }

    carregarDadosPessoa(id: Number) {
        this.pessoaService.buscarPorId(id).subscribe({
            next: (response) => {
                this.pessoa = response;
                const dataNasc = response.dataNascimento;
                this.dadosPessoaisForm.patchValue({
                    nome: response.nome,
                    cpfCnpj: response.cpfCnpj,
                    telefone: response.telefone,
                    dtNascimento: new Date(dataNasc?.toString()!),
                    email: this.authService.getUserUpn(),
                });
            }
        });
    }
}
