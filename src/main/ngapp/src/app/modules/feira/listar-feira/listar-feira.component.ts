import { AfterViewInit, Component, OnInit, ViewChild } from '@angular/core';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { ActivatedRoute, Router } from '@angular/router';
import { catchError, map, merge, of, startWith, switchMap } from 'rxjs';
import { Feira } from 'src/app/model/feira';
import { Pessoa } from 'src/app/model/pessoa';
import { Usuario } from 'src/app/model/usuario';
import { FeiraService } from 'src/app/shared/services/feira.service';

@Component({
  selector: 'app-listar-feira',
  templateUrl: './listar-feira.component.html',
  styleUrls: ['./listar-feira.component.scss']
})
export class ListarFeiraComponent implements OnInit, AfterViewInit {

 colunas: string[] = ['id', 'nome', 'dataEvento', 'estado','cidade','endereco', 'acoes'];
  dataSource = new MatTableDataSource<Feira>([]);

@ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;
  totalElementos = 0;
  isLoadingResults = true;

  constructor(private router: Router,
    private route: ActivatedRoute,
    private feiraService: FeiraService
  ) { }

  ngOnInit(): void {
  }

    ngAfterViewInit() {
    this.sort.sortChange.subscribe(() => this.paginator.pageIndex = 0);

    this.carregarDados();
  }


  detalhar(feira: any) {
    this.router.navigate(['/feiras/detalhar', 1])
  }

deletar(pessoa: Pessoa) {
    if(confirm('Deseja excluir?')) {
        this.feiraService.deletar(pessoa.id).subscribe(() => {
            this.paginator.page.emit();
        });
    }
  }
  editar(feira:any) {
    this.router.navigate([`/feiras/editar/${feira.id}`])
  }

   private carregarDados() {
      merge(this.sort.sortChange, this.paginator.page)
        .pipe(
          startWith({}),
          switchMap(() => {
            this.isLoadingResults = true;
            return this.buscarNoServico();
          }),
          map((res: any) => {
            this.isLoadingResults = false;
            if (res === null) return [];

            this.totalElementos = res.totalElements;
            return res.dados;
          })
        ).subscribe(data => this.dataSource = data);
    }

    private buscarNoServico() {
      return this.feiraService.listarPaginado(
        this.paginator.pageIndex,
        this.paginator.pageSize,
        this.sort.active,
        this.sort.direction
      ).pipe(catchError(() => of(null)));
    }
}
