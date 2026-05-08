import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { ProcessoRoutingModule } from './processo-routing.module';
import { ProcessoComponent } from './processo.component';
import { CadastrarProcessoComponent } from './cadastrar-processo/cadastrar-processo.component';
import { RouterModule } from '@angular/router';
import { BaseModule } from 'src/app/widget/base/base.module';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatButtonModule } from '@angular/material/button';
import { MatDividerModule } from '@angular/material/divider';
import { MatRadioModule } from '@angular/material/radio';
import { IconModule } from 'src/app/widget/icon/icon.module';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { DirectiveModule } from 'src/app/shared/directives/directive.module';
import { MatAutocompleteModule } from "@angular/material/autocomplete";
import { ListarProcessosComponent } from './listar-processos/listar-processos.component';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';


@NgModule({
  declarations: [
    ProcessoComponent,
    CadastrarProcessoComponent,
    ListarProcessosComponent
  ],
  imports: [
    CommonModule,
    ProcessoRoutingModule,
    RouterModule,
    HttpClientModule,
    BaseModule,
    FormsModule,
    MatInputModule,
    MatFormFieldModule,
    MatButtonModule,
    MatDividerModule,
    ReactiveFormsModule,
    MatRadioModule,
    IconModule,
    MatDatepickerModule,
    MatNativeDateModule,
    DirectiveModule,
    MatAutocompleteModule,
    MatTableModule,
    MatPaginatorModule
  ]
})
export class ProcessoModule { }
