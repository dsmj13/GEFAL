import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { LoginRoutingModule } from './login-routing.module';
import { LoginComponent } from './login.component';
import { IconModule } from 'src/app/widget/icon/icon.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatInputModule } from "@angular/material/input";
import { MatDividerModule } from "@angular/material/divider";
import { MatButtonModule } from "@angular/material/button";
import { HttpClientModule } from '@angular/common/http';
import { RouterModule } from '@angular/router';
import { ValidarTokenComponent } from './validar-token/validar-token.component';
import { AtualizarSenhaComponent } from './atualizar-senha/atualizar-senha.component';
import { CriarOrganizadorComponent } from './criar-organizador/criar-organizador.component';
import { MatRadioButton, MatRadioModule } from '@angular/material/radio';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { NgxMaskModule } from 'ngx-mask';
import { MatIconModule } from '@angular/material/icon';


@NgModule({
  declarations: [
    LoginComponent,
    ValidarTokenComponent,
    AtualizarSenhaComponent,
    CriarOrganizadorComponent
  ],
  imports: [
    CommonModule,
    LoginRoutingModule,
    IconModule,
    FormsModule,
    ReactiveFormsModule,
    MatInputModule,
    MatDividerModule,
    MatButtonModule,
    MatRadioModule,
    MatDatepickerModule,
    MatNativeDateModule,
    RouterModule,
    NgxMaskModule,
    MatIconModule
  ]
})
export class LoginModule { }
