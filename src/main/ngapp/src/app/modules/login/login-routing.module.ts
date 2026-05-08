import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './login.component';
import { ValidarTokenComponent } from './validar-token/validar-token.component';
import { CriarOrganizadorComponent } from './criar-organizador/criar-organizador.component';
import { AtualizarSenhaComponent } from './atualizar-senha/atualizar-senha.component';

const routes: Routes = [{ path: '', component: LoginComponent },
  { path: 'validar-token/:token', component: ValidarTokenComponent },
  { path: 'cadastrar-organizador', component: CriarOrganizadorComponent },
  { path: ':id/atualizar-senha', component: AtualizarSenhaComponent }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class LoginRoutingModule { }
