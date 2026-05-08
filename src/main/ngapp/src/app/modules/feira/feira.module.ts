import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { FeiraRoutingModule } from './feira-routing.module';
import { FeiraComponent } from './feira.component';
import { CadastrarFeiraComponent } from './cadastrar-feira/cadastrar-feira.component';
import { BaseModule } from 'src/app/widget/base/base.module';
import { RouterModule } from '@angular/router';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatButtonModule } from '@angular/material/button';
import { MatDividerModule } from '@angular/material/divider';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { ListarFeiraComponent } from './listar-feira/listar-feira.component';
import { IconModule } from 'src/app/widget/icon/icon.module';
import { DetalharFeiraComponent } from './detalhar-feira/detalhar-feira.component';
import { CadastrarLoteFeiraComponent } from './cadastrar-lote-feira/cadastrar-lote-feira.component';
import {MatCheckboxModule} from '@angular/material/checkbox';
import { MatAutocompleteModule } from '@angular/material/autocomplete';
import { MatSortModule } from '@angular/material/sort';
import { CriarSetorComponent } from './criar-setor/criar-setor.component';
import { DetalharSetorComponent } from './detalhar-setor/detalhar-setor.component';
import { NgxMaskModule } from 'ngx-mask';


@NgModule({
    declarations: [
        FeiraComponent,
        CadastrarFeiraComponent,
        ListarFeiraComponent,
        DetalharFeiraComponent,
        CadastrarLoteFeiraComponent,
        CriarSetorComponent,
        DetalharSetorComponent
    ],
    imports: [
        CommonModule,
        FeiraRoutingModule,
        RouterModule,
        HttpClientModule,
        BaseModule,
        FormsModule,
        ReactiveFormsModule,
        MatInputModule,
        MatFormFieldModule,
        MatButtonModule,
        MatDividerModule,
        MatDatepickerModule,
        MatNativeDateModule,
        MatTableModule,
        MatPaginatorModule,
        MatSortModule,
        IconModule,
        MatCheckboxModule,
        MatAutocompleteModule,
        NgxMaskModule
    ]
})
export class FeiraModule { }
