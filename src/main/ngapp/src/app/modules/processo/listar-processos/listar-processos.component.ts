import { Component, OnInit, ViewChild } from '@angular/core';
import { MatPaginator } from '@angular/material/paginator';
import { MatTableDataSource } from '@angular/material/table';
import { Processo } from 'src/app/model/processo';

@Component({
  selector: 'app-listar-processos',
  templateUrl: './listar-processos.component.html',
  styleUrls: ['./listar-processos.component.scss']
})
export class ListarProcessosComponent implements OnInit {

   colunas: string[] = ['titulo', 'numeroProcesso', 'dataAbertura', 'honorarios', 'acoes'];
  dataSource = new MatTableDataSource<Processo>([]);

  @ViewChild(MatPaginator) paginator!: MatPaginator;

  ngOnInit(): void {
    this.carregarProcessos();
  }

  carregarProcessos() {
    // Simulação de dados mockados
    const processos: Processo[] = [
      {
        id: 1,
        titulo: 'Ação Trabalhista',
        numeroProcesso: '1234567-89.2024.5.01.0001',
        dataAbertura: '2024-10-01',
        honorarios: 5000.00
      },
      {
        id: 2,
        titulo: 'Inventário João',
        numeroProcesso: '9876543-21.2023.8.26.0001',
        dataAbertura: '2023-12-15',
        honorarios: 15000.75
      }
    ];

    this.dataSource = new MatTableDataSource<Processo>(processos);
    this.dataSource.paginator = this.paginator;
  }

   editar(processo: Processo) {
    console.log('Editar processo:', processo);
    // Exemplo: navegar para edição ou abrir um modal
  }
}
