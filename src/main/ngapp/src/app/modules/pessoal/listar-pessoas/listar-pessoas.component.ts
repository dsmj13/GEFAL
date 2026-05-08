import { AfterViewInit, Component, OnInit, ViewChild } from '@angular/core';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { Router } from '@angular/router';
import { catchError, map, merge, of, startWith, switchMap } from 'rxjs';
import { Pessoa } from 'src/app/model/pessoa';
import { Usuario } from 'src/app/model/usuario';
import { PessoaService } from 'src/app/shared/services/pessoa.service';

@Component({
  selector: 'app-listar-pessoas',
  templateUrl: './listar-pessoas.component.html',
  styleUrls: ['./listar-pessoas.component.scss']
})
export class ListarPessoasComponent implements OnInit, AfterViewInit {
 colunas: string[] = ['id', 'nome', 'dataNascimento', 'cpfCnpj', 'telefone', 'lote', 'acoes'];
  dataSource = new MatTableDataSource<Pessoa>([]);

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;
  totalElementos = 0;
  isLoadingResults = true;

  constructor(private pessoaService: PessoaService,
    private router: Router
  ){}

  ngOnInit(): void {
}

  ngAfterViewInit() {
    this.sort.sortChange.subscribe(() => this.paginator.pageIndex = 0);

    this.carregarDados();
  }

  alocar(pessoa: Pessoa){
    this.router.navigate([`/feirantes/alocar/${pessoa.id}`])
  }

  editar(pessoa: Pessoa) {
        this.router.navigate([`/feirantes/editar/${pessoa.id}`])
  }

deletar(pessoa: Pessoa) {
    if(confirm('Deseja excluir?')) {
        this.pessoaService.deletar(pessoa.id).subscribe(() => {
            this.paginator.page.emit();
        });
    }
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
    return this.pessoaService.listarPaginado(
      this.paginator.pageIndex,
      this.paginator.pageSize,
      this.sort.active,
      this.sort.direction
    ).pipe(catchError(() => of(null)));
  }

}
