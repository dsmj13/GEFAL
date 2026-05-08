import { Component, OnInit } from '@angular/core';
import { MatTableDataSource } from '@angular/material/table';
import { ActivatedRoute, Router } from '@angular/router';
import { Lote } from 'src/app/model/lote';
import { Setor } from 'src/app/model/Setor';
import { LoteService } from 'src/app/shared/services/lote.service';
import { SetorService } from 'src/app/shared/services/setor.service';

@Component({
    selector: 'app-detalhar-setor',
    templateUrl: './detalhar-setor.component.html',
    styleUrls: ['./detalhar-setor.component.scss']
})
export class DetalharSetorComponent implements OnInit {

    setor?: any;

    idFeira?: Number;

    colunas: string[] = ['id', 'numeroLote', 'largura', 'comprimento', 'temPontoEnergia', 'temPontoAgua', 'acoes'];
    dataSource = new MatTableDataSource<Lote>([]);

    constructor(
        private router: Router,
        private route: ActivatedRoute,
        private setorService: SetorService,
        private loteService: LoteService
    ) { }

    ngOnInit(): void {
        const feiraId = this.route.snapshot.paramMap.get('id');
        const setorId = this.route.snapshot.paramMap.get('idSetor');
        this.buscarSetorPorId(Number(setorId));
        this.idFeira = Number(feiraId);
    }

    private buscarSetorPorId(id: Number) {
        this.setorService.buscarSetorPorId(id).subscribe({
            next: (response) => {
                this.setor = response;
                this.dataSource = new MatTableDataSource<Lote>(response.lotes);
            },
            error: (err) => { },
            complete: () => { }
        });
    }

    criarLote() {
        this.router.navigate([`/feiras/detalhar/${this.idFeira}/setores/detalhar-setor/${this.setor?.id}/criar-lote`]);
    }
    editar(lote: any) {
         this.router.navigate([`/feiras/detalhar/${this.idFeira}/setores/detalhar-setor/${this.setor?.id}/editar-lote/${this.setor.id}`]);
    }

     deletar(lote: Lote) {
     if(confirm('Deseja excluir?')) {
         this.loteService.deletar(lote.id).subscribe(() => {
             this.buscarSetorPorId(this.setor.id);
         });
     }
   }

}
