import { BreakpointObserver } from '@angular/cdk/layout';
import { StepperOrientation } from '@angular/cdk/stepper';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { catchError, debounceTime, distinctUntilChanged, map, Observable, of, switchMap, tap } from 'rxjs';
import { Alocacao } from 'src/app/model/alocacao';
import { Feira } from 'src/app/model/feira';
import { Lote } from 'src/app/model/lote';
import { Pessoa } from 'src/app/model/pessoa';
import { Setor } from 'src/app/model/Setor';
import { FeiraService } from 'src/app/shared/services/feira.service';
import { LoteService } from 'src/app/shared/services/lote.service';
import { NotificacaoService } from 'src/app/shared/services/notificacao.service';
import { PessoaService } from 'src/app/shared/services/pessoa.service';
import { SetorService } from 'src/app/shared/services/setor.service';

@Component({
    selector: 'app-alocacao',
    templateUrl: './alocacao.component.html',
    styleUrls: ['./alocacao.component.scss']
})
export class AlocacaoComponent implements OnInit {


    idFeirante!: Number;

    alocacaoForm = this.formBuilder.group({
        feira: [null, Validators.required],
        setor: [{ value: null, disabled: true }, Validators.required],
        lote: [{ value: null, disabled: true }, Validators.required]
    });

    feirasFiltradas!: Observable<Feira[]>;
    setoresFiltrados!: Observable<Setor[]>;
    lotesFiltrados!: Observable<Lote[]>;
    stepperOrientation!: Observable<StepperOrientation>;


    constructor(private formBuilder: FormBuilder,
        private feiraService: FeiraService,
        private setorService: SetorService,
        private loteService: LoteService,
        private pessoaService: PessoaService,
        private notificacaoService: NotificacaoService,
        private router: Router,
        private route: ActivatedRoute,
        breakpointObserver: BreakpointObserver) {

        this.stepperOrientation = breakpointObserver
            .observe('(min-width: 800px)')
            .pipe(map(({ matches }) => (matches ? 'horizontal' : 'vertical')));

    }
    ngOnInit(): void {
        this.idFeirante = Number(this.route.snapshot.paramMap.get('idPessoa'));
        this.setupAutoCompletes();
    }

    private setupAutoCompletes() {
        this.feirasFiltradas = this.alocacaoForm.get('feira')!.valueChanges.pipe(
            debounceTime(300),
            distinctUntilChanged(),
            tap(() => this.resetDependents('feira')),
            switchMap(value => this.filterService(this.feiraService, value))
        );

        this.setoresFiltrados = this.alocacaoForm.get('setor')!.valueChanges.pipe(
            debounceTime(300),
            distinctUntilChanged(),
            tap(() => this.resetDependents('setor')),
            switchMap(value => {
                const feiraId = this.alocacaoForm.get('feira')?.value?.id;
                return feiraId ? this.filterService(this.setorService, value, feiraId) : of([]);
            })
        );

        this.lotesFiltrados = this.alocacaoForm.get('lote')!.valueChanges.pipe(
            debounceTime(300),
            distinctUntilChanged(),
            switchMap(value => {
                const setorId = this.alocacaoForm.get('setor')?.value?.id;
                return setorId ? this.filterService(this.loteService, value, setorId) : of([]);
            })
        );
    }

    private resetDependents(trigger: 'feira' | 'setor') {
        if (trigger === 'feira') {
            this.alocacaoForm.get('setor')?.reset();
            this.alocacaoForm.get('setor')?.disable();
            this.alocacaoForm.get('lote')?.reset();
            this.alocacaoForm.get('lote')?.disable();

            const feira = this.alocacaoForm.get('feira')?.value;
            if (feira && feira.id) this.alocacaoForm.get('setor')?.enable();
        }

        if (trigger === 'setor') {
            this.alocacaoForm.get('lote')?.reset();
            this.alocacaoForm.get('lote')?.disable();

            const setor = this.alocacaoForm.get('setor')?.value;
            if (setor && setor.id) this.alocacaoForm.get('lote')?.enable();
        }
    }

    private filterService(service: any, value: any, parentId?: number): Observable<any[]> {
        const term = typeof value === 'string' ? value : '';
        if (term.length < 2 && !parentId) return of([]);

        return service.findByTerm(term, parentId).pipe(
            catchError(() => of([]))
        );
    }

    displayFn(entity: any): string {
        if (!entity) return '';
        return entity.nome || entity.numeroLote || '';
    }

    finalizarAlocacao() {
        if (this.alocacaoForm.valid) {

            const feira: Feira = new Object() as Feira;
            const setor: Setor = new Object() as Setor;
            const lote: Lote = new Object() as Lote;
            const pessoa: Pessoa = new Object() as Pessoa

            feira.id = this.alocacaoForm.get('feira')?.value?.id;
            setor.id = this.alocacaoForm.get('setor')?.value?.id;
            lote.id = this.alocacaoForm.get('lote')?.value?.id;
            pessoa.id = this.idFeirante;

            const alocacao: Alocacao = new Object as Alocacao;
            alocacao.lote = lote;
            alocacao.pessoa = pessoa;

            this.pessoaService.alocarPessoa(alocacao).subscribe({
                next:(response) =>{
                    this.notificacaoService.success('Pessoa alocada com sucesso');
                    this.router.navigate([`/feirantes/listar`])
                }
            })

        }
    }
}
