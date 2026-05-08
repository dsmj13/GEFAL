import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { PessoalRoutingModule } from './pessoal-routing.module';
import { PessoalComponent } from './pessoal.component';
import { CadastrarPessoaComponent } from './cadastrar-pessoa/cadastrar-pessoa.component';
import { BaseModule } from 'src/app/widget/base/base.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatButtonModule } from '@angular/material/button';
import { MatDividerModule } from '@angular/material/divider';
import { RouterModule } from '@angular/router';
import { HttpClientModule } from '@angular/common/http';
import { MatRadioModule } from "@angular/material/radio";
import { IconModule } from 'src/app/widget/icon/icon.module';
import { MatDatepickerModule } from "@angular/material/datepicker";
import { MatNativeDateModule } from '@angular/material/core';
import { ListarPessoasComponent } from './listar-pessoas/listar-pessoas.component';
import { MatPaginatorModule } from "@angular/material/paginator";
import { MatTableModule } from "@angular/material/table";
import { MatSortModule } from '@angular/material/sort';
import { AlocacaoComponent } from './alocacao/alocacao.component';
import {MatStepperModule} from '@angular/material/stepper';
import { MatAutocompleteModule } from '@angular/material/autocomplete';
import { NgxMaskModule } from 'ngx-mask';


@NgModule({
  declarations: [
    PessoalComponent,
    CadastrarPessoaComponent,
    ListarPessoasComponent,
    AlocacaoComponent,
  ],
  imports: [
    CommonModule,
    PessoalRoutingModule,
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
    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatStepperModule,
    MatAutocompleteModule,
    NgxMaskModule
  ]
})
export class PessoalModule { }
