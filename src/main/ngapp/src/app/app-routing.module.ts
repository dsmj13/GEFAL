import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './config/guard/auth.guard';

const routes: Routes = [{ path: 'informacoes', loadChildren: () => import('./modules/informacoes/informacoes.module').then(m => m.InformacoesModule) },
{ path: 'login', loadChildren: () => import('./modules/login/login.module').then(m => m.LoginModule) },
{ path: 'inicio', loadChildren: () => import('./modules/inicio/inicio.module').then(m => m.InicioModule), canActivate: [AuthGuard], data: { roles: ['FEIRANTE', 'ORGANIZADOR'] } },
{ path: 'feirantes', loadChildren: () => import('./modules/pessoal/pessoal.module').then(m => m.PessoalModule), data: { roles: ['FEIRANTE', 'ORGANIZADOR'] } },
{ path: 'feiras', loadChildren: () => import('./modules/feira/feira.module').then(m => m.FeiraModule), data: { roles: ['FEIRANTE', 'ORGANIZADOR'] } },
{ path: '**', redirectTo: '/login', pathMatch: 'full' }];

@NgModule({
  imports: [RouterModule.forRoot(routes, { useHash: true })],
  exports: [RouterModule]
})
export class AppRoutingModule { }
