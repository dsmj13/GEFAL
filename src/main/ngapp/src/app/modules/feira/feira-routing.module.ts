import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { FeiraComponent } from './feira.component';
import { CadastrarFeiraComponent } from './cadastrar-feira/cadastrar-feira.component';
import { ListarFeiraComponent } from './listar-feira/listar-feira.component';
import { DetalharFeiraComponent } from './detalhar-feira/detalhar-feira.component';
import { CadastrarLoteFeiraComponent } from './cadastrar-lote-feira/cadastrar-lote-feira.component';
import { CriarSetorComponent } from './criar-setor/criar-setor.component';
import { DetalharSetorComponent } from './detalhar-setor/detalhar-setor.component';

const routes: Routes = [{ path: '', component: FeiraComponent,
     children:[{path:'cadastrar', component: CadastrarFeiraComponent},
        {path:'editar/:idFeira', component: CadastrarFeiraComponent},
        {path:'listar', component: ListarFeiraComponent},
        {path:'detalhar/:id', component: DetalharFeiraComponent},
        {path:'detalhar/:id/setores/criar-setor', component: CriarSetorComponent},
        {path:'detalhar/:id/setores/editar-setor/:idSetor', component: CriarSetorComponent},
        {path:'detalhar/:id/setores/detalhar-setor/:idSetor', component: DetalharSetorComponent},
        {path:'detalhar/:id/setores/detalhar-setor/:idSetor/criar-lote', component: CadastrarLoteFeiraComponent},
        {path:'detalhar/:id/setores/detalhar-setor/:idSetor/editar-lote/:idLote', component: CadastrarLoteFeiraComponent}
     ]}];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class FeiraRoutingModule { }
