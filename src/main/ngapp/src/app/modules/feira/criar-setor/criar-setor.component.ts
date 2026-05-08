import { Location } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Feira } from 'src/app/model/feira';
import { Setor } from 'src/app/model/Setor';
import { FeiraService } from 'src/app/shared/services/feira.service';
import { NotificacaoService } from 'src/app/shared/services/notificacao.service';
import { SetorService } from 'src/app/shared/services/setor.service';

@Component({
    selector: 'app-criar-setor',
    templateUrl: './criar-setor.component.html',
    styleUrls: ['./criar-setor.component.scss']
})
export class CriarSetorComponent implements OnInit {

    idFeira?: number;
    isEdit: Boolean = false;
    setor!: Setor;

    setorForm: FormGroup = this.formBuilder.group({
        nome: new FormControl('', [Validators.required]),
        corIdentificacao: new FormControl('', [Validators.required])
    });

    constructor(private formBuilder: FormBuilder,
        private route: ActivatedRoute,
        private router: Router,
        private feiraService: FeiraService,
        private setorService: SetorService,
        private notificacaoService: NotificacaoService,
        private location: Location
    ) { }


    ngOnInit(): void {
        this.idFeira = Number(this.route.snapshot.paramMap.get('id'));

        this.route.url.subscribe(url => {
            this.isEdit = url.some(segment => segment.path === 'editar-setor');
            if (this.isEdit) {
                const idSetor = Number(this.route.snapshot.paramMap.get('idSetor'));
                this.carregarDadosSetor(idSetor);
            }
        });

    }

    carregarDadosSetor(id: Number) {
        this.setorService.buscarSetorPorId(id).subscribe({
            next: (response)=>{
               this.setor = response
               this.setorForm.patchValue(response)
            }
        })

    }

    SalvarSetor() {
        if (this.setorForm.valid) {
            const feira: Feira = new Object as Feira;
            feira.id = this.idFeira;
            const setor: Setor = this.setorForm.getRawValue();
            setor.feira = feira;
            this.setorService.cadastrarSetor(setor).subscribe({
                next: (response) => {
                    this.setorForm.reset();
                    this.notificacaoService.success("Cadastro de setor realizado com sucesso");
                    this.router.navigate([`/feiras/detalhar/${this.idFeira}`]);
                },
                error: (err) => { },
                complete: () => { }
            });

        }
    }

    acaoButton() {
        if (this.isEdit) {
            this.editarDadosSetor();
        } else {
            this.SalvarSetor();
        }

    }

    editarDadosSetor(): void {
        if (this.setorForm.valid) {
            this.setor.nome = this.setorForm.controls['nome'].value;
            this.setor.corIdentificacao = this.setorForm.controls['corIdentificacao'].value;
            this.setorService.atualizar(this.setor).subscribe({
                next: (response) => {
                    this.notificacaoService.success("Setor atualizado com sucesso.");
                    this.router.navigate([`/feiras/detalhar/${this.idFeira}`]);
                }
            });
        }
    }

    cancelar(): void {
        this.location.back();
    }
}
