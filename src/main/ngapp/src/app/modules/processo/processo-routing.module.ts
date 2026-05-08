import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ProcessoComponent } from './processo.component';
import { CadastrarProcessoComponent } from './cadastrar-processo/cadastrar-processo.component';
import { ListarProcessosComponent } from './listar-processos/listar-processos.component';

const routes: Routes = [{ path: '', component: ProcessoComponent,
  children: [{path: 'cadastrar', component: CadastrarProcessoComponent},
    {path: 'listar-processos', component: ListarProcessosComponent}
  ]
 }];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ProcessoRoutingModule { }
