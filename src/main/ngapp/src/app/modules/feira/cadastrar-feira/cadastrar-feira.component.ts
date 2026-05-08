import { formatDate, Location } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Feira } from 'src/app/model/feira';
import { FeiraService } from 'src/app/shared/services/feira.service';
import { LocalidadeService } from 'src/app/shared/services/localidade.service';
import { NotificacaoService } from 'src/app/shared/services/notificacao.service';

@Component({
    selector: 'app-cadastrar-feira',
    templateUrl: './cadastrar-feira.component.html',
    styleUrls: ['./cadastrar-feira.component.scss']
})
export class CadastrarFeiraComponent implements OnInit {

    isEdit: Boolean = false;
    feira!: Feira

    feiraForm: FormGroup = this.formBuilder.group({
        nome: new FormControl('', [Validators.required]),
        dataEvento: new FormControl('', [Validators.required]),
        cep: new FormControl('', [Validators.required]),
        estado: new FormControl('', [Validators.required]),
        cidade: new FormControl('', [Validators.required]),
        endereco: new FormControl('', [Validators.required]),
        complemento: new FormControl(''),
        numero: new FormControl('', [Validators.required]),
        feiraPermanente: new FormControl(false, [Validators.required])
    });

    constructor(private formBuilder: FormBuilder,
        private localidadeService: LocalidadeService,
        private feiraService: FeiraService,
        private notificacaoService: NotificacaoService,
        private router: Router,
        private route: ActivatedRoute,
        private location: Location
    ) { }

    ngOnInit(): void {
              this.route.url.subscribe(url => {
            this.isEdit = url.some(segment => segment.path === 'editar');

            if (this.isEdit) {
                const IdFeira = Number(this.route.snapshot.paramMap.get('idFeira'));
                this.carregarDadosFeira(IdFeira);
            }
        });
    }



    acaoButton(){
        if(this.isEdit){
            this.editarFeira();
        } else {
            this.SalvarFeira();
        }
    }

    carregarDadosFeira(id: Number) {
        this.feiraService.buscarFeiraPorId(id).subscribe({
            next: (response) => {
                this.feira = response
                this.feiraForm.patchValue(response)
                this.feiraForm.patchValue({
                    dataEvento: new Date(response.dataEvento?.toString()!)
                })
            }

        })
    }

    SalvarFeira(): void {
        if (this.feiraForm.valid) {
            const feira: Feira = this.feiraForm.getRawValue();
            const rawDate = this.feiraForm.controls['dataEvento'].value;
            const dataEvento = formatDate(rawDate, "yyyy-MM-dd'T'HH:mm:ss", 'pt-BR');
            feira.dataEvento = dataEvento
            this.feiraService.cadastrarFeira(feira).subscribe({
                next: (response) => {
                    this.notificacaoService.success('Feira cadastrada com sucesso');
                    this.feiraForm.reset();
                    this.router.navigate(['/feiras/listar'])
                },
                error: (err) => { },
                complete: () => { }
            });
        }
    }

    editarFeira(): void {
    if (this.feiraForm.valid) {
            const feira: Feira = this.feiraForm.getRawValue();
            const rawDate = this.feiraForm.controls['dataEvento'].value;
            const dataEvento = formatDate(rawDate, "yyyy-MM-dd'T'HH:mm:ss", 'pt-BR');
            feira.dataEvento = dataEvento
            feira.id = this.feira.id
            this.feiraService.editar(feira).subscribe({
                next: (response) => {
                    this.notificacaoService.success('Feira atualizda com sucesso');
                    this.feiraForm.reset();
                    this.router.navigate(['/feiras/listar'])
                },
                error: (err) => { },
                complete: () => { }
            });
        }
    }

    buscarEnderecoPorCep(event: any) {
        const cepLimpo = this.feiraForm.get('cep')?.value;
        if (cepLimpo.length === 8) {
            this.localidadeService.buscarEnderecoPorCep(event.target.value).subscribe({
                next: (response) => {
                    this.feiraForm.controls['cidade'].setValue(response.localidade);
                    this.feiraForm.controls['estado'].setValue(response.uf);
                    this.feiraForm.controls['endereco'].setValue(`${response.logradouro} ${response.bairro}`);
                    this.feiraForm.controls['complemento'].setValue(response.complemento);
                },
                error: (err) => {
                    console.log(err);
                }
            });
        }
    }

    cancelar(){
        this.location.back();
    }
}
