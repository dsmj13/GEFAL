import { Location } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Observable } from 'rxjs';
import { Lote } from 'src/app/model/lote';
import { Setor } from 'src/app/model/Setor';
import { LoteService } from 'src/app/shared/services/lote.service';
import { NotificacaoService } from 'src/app/shared/services/notificacao.service';

@Component({
    selector: 'app-cadastrar-lote-feira',
    templateUrl: './cadastrar-lote-feira.component.html',
    styleUrls: ['./cadastrar-lote-feira.component.scss']
})
export class CadastrarLoteFeiraComponent implements OnInit {

    setorId!: Number;
    feiraId!: Number;
    lote!: Lote
    isEdit: Boolean = false;

    loteForm: FormGroup = this.formBuilder.group({
        numeroLote: new FormControl('', [Validators.required]),
        largura: new FormControl('', [Validators.required]),
        comprimento: new FormControl('', [Validators.required]),
        temPontoEnergia: new FormControl(false, []),
        temPontoAgua: new FormControl(false, []),
    });


    constructor(private formBuilder: FormBuilder,
        private loteService: LoteService,
        private route: ActivatedRoute,
        private router: Router,
        private notificacaoService: NotificacaoService,
        private location: Location
    ) {

    }


    ngOnInit(): void {
        this.feiraId = Number(this.route.snapshot.paramMap.get('id'));
        this.setorId = Number(this.route.snapshot.paramMap.get('idSetor'));

                this.route.url.subscribe(url => {
            this.isEdit = url.some(segment => segment.path === 'editar-lote');
            if (this.isEdit) {
                const idLote = Number(this.route.snapshot.paramMap.get('idLote'));
                this.carregarDadosLote(idLote);
            }
        });
    }

        carregarDadosLote(id: Number) {
        this.loteService.buscarLotePorId(id).subscribe({
            next: (response)=>{
               this.lote = response
               this.loteForm.patchValue(response)
            }
        })
    }

   acaoButton() {
        if (this.isEdit) {
            this.editarDadosLote();
        } else {
            this.SalvarLote();
        }

    }

    SalvarLote(): void {
        if (this.loteForm.valid) {
            const setor: Setor = new Object as Setor;
            const lote = this.loteForm.getRawValue();
            setor.id = this.setorId;
            lote.setor = setor;
            this.loteService.cadastrarLote(lote).subscribe({
                next: (response) =>{
                    this.loteForm.reset();
                    this.notificacaoService.success("Lote cadastrado com sucesso")
                    this.router.navigate([`/feiras/detalhar/${this.feiraId}/setores/detalhar-setor/${this.setorId}`])
                }
            })
        }
    }

        editarDadosLote(): void {
        if (this.loteForm.valid) {
            this.lote.numeroLote = this.loteForm.controls['numeroLote'].value;
            this.lote.comprimento = this.loteForm.controls['comprimento'].value;
            this.lote.largura = this.loteForm.controls['largura'].value;
            this.lote.temPontoAgua = this.loteForm.controls['temPontoAgua'].value;
            this.lote.temPontoEnergia = this.loteForm.controls['temPontoEnergia'].value;
            this.loteService.atualizar(this.lote).subscribe({
                next: (response) => {
                    this.notificacaoService.success("Setor atualizado com sucesso.");
                    this.router.navigate([`/feiras/detalhar/${this.feiraId}/setores/detalhar-setor/${this.setorId}`])
                }
            });
        }
    }

    cancelar(): void {
        this.location.back();
    }
}
