import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Alocacao } from 'src/app/model/alocacao';
import { Pessoa } from 'src/app/model/pessoa';
import { environment } from 'src/environments/environment';

@Injectable({
    providedIn: 'root'
})
export class PessoaService {

    constructor(private httpClient: HttpClient) { }

    cadastrarPessoa(pessoa: Pessoa): Observable<any> {
        return this.httpClient.post(`${environment.gefalResourceUrl}/pessoas`, pessoa);
    }

    listarPaginado(page: Number,
        size: Number, sortField: string, sortOrder: String, id?: Number, nome?: String,
        cpfCnpj?: String, dataNascimento?: String
    ) {
        const params = new HttpParams()
            .set('page', page.toString())
            .set('size', size.toString())
            .set('sortField', sortField || 'id')
            .set('sortOrder', sortOrder.toUpperCase() || 'ASC');

        if (id) {
            params.set('id', id.toString());
        }

        if (nome) {
            params.set('nome', nome.toString());
        }
        if (cpfCnpj) {
            params.set('cpfCnpj', cpfCnpj.toString());
        }
        if (dataNascimento) {
            params.set('dataNascimento', dataNascimento.toString());
        }


        return this.httpClient.get(`${environment.gefalResourceUrl}/v1/pessoas`, { params });
    }

    deletar(id: Number | undefined) {
        return this.httpClient.delete(`${environment.gefalResourceUrl}/v1/pessoas/${id}`);
    }

    buscarPorId(id: Number | undefined): Observable<Pessoa> {
        return this.httpClient.get(`${environment.gefalResourceUrl}/v1/pessoas/${id}`);
    }

    atualizar(pessoa: Pessoa) {
        return this.httpClient.put(`${environment.gefalResourceUrl}/v1/pessoas/${pessoa.id}`, pessoa);
    }

    alocarPessoa(alocacao: Alocacao){
         return this.httpClient.post(`${environment.gefalResourceUrl}/v1/pessoas/alocar`, alocacao);
    }
}
