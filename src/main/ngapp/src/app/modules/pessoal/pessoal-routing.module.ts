import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { PessoalComponent } from './pessoal.component';
import { CadastrarPessoaComponent } from './cadastrar-pessoa/cadastrar-pessoa.component';
import { ListarPessoasComponent } from './listar-pessoas/listar-pessoas.component';
import { AlocacaoComponent } from './alocacao/alocacao.component';

const routes: Routes = [{
    path: '', component: PessoalComponent,
    children: [{ path: 'cadastrar', component: CadastrarPessoaComponent },
    { path: 'listar', component: ListarPessoasComponent },
    { path: 'editar/:idPessoa', component: CadastrarPessoaComponent },
    { path: 'alocar/:idPessoa', component: AlocacaoComponent },
    ]
}];

@NgModule({
    imports: [RouterModule.forChild(routes)],
    exports: [RouterModule]
})
export class PessoalRoutingModule { }
