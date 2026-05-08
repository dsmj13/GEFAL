import { Component, OnInit, ViewChild } from '@angular/core';
import { MatPaginator } from '@angular/material/paginator';
import { MatTableDataSource } from '@angular/material/table';
import { ActivatedRoute, Router } from '@angular/router';
import { Feira } from 'src/app/model/feira';
import { Lote } from 'src/app/model/lote';
import { Setor } from 'src/app/model/Setor';
import { FeiraService } from 'src/app/shared/services/feira.service';
import { NotificacaoService } from 'src/app/shared/services/notificacao.service';
import { SetorService } from 'src/app/shared/services/setor.service';

@Component({
    selector: 'app-detalhar-feira',
    templateUrl: './detalhar-feira.component.html',
    styleUrls: ['./detalhar-feira.component.scss']
})
export class DetalharFeiraComponent implements OnInit {

    feira?: any;
    colunas: string[] = ['id', 'nome', 'corIdentificacao', 'acoes'];
    dataSource = new MatTableDataSource<Setor>([]);

    @ViewChild(MatPaginator) paginator!: MatPaginator;

    constructor(private router: Router,
        private route: ActivatedRoute,
        private feiraService: FeiraService,
        private notificacaoService: NotificacaoService,
        private setorService: SetorService
    ) { }

    ngOnInit(): void {
        const feiraId = this.route.snapshot.paramMap.get('id');
        this.buscarFeiraPorID(Number(feiraId));
    }

    buscarLotes() {


        this.dataSource.paginator = this.paginator;
    }

    buscarFeiraPorID(id: Number) {
        this.feiraService.buscarFeiraPorId(id).subscribe({
            next: (response) => {
                this.feira = response;
                this.dataSource = new MatTableDataSource<Setor>(response.setores);
            },
            error: (err)=>{},
            complete: ()=>{}
        })

    }

 deletar(setor: Setor) {
     if(confirm('Deseja excluir?')) {
         this.setorService.deletar(setor.id).subscribe(() => {
             this.buscarFeiraPorID(this.feira.id);
         });
     }
   }

    detalhar(Setor: any){
        this.router.navigate([`/feiras/detalhar/${this.feira.id}/setores/detalhar-setor/${Setor.id}`]);
    }

    editar(Setor: any) {
        this.router.navigate([`/feiras/detalhar/${this.feira.id}/setores/editar-setor/${Setor.id}`]);
    }

    criarSetor(idFeira: Number): void {
        this.router.navigate([`/feiras/detalhar/${idFeira}/setores/criar-setor`]);
    }
}

