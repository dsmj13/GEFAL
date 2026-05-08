import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Setor } from 'src/app/model/Setor';
import { environment } from 'src/environments/environment';

@Injectable({
    providedIn: 'root'
})
export class SetorService {


    constructor(private httpClient: HttpClient) { }

    cadastrarSetor(setor: Setor): Observable<any> {
        return this.httpClient.post(`${environment.gefalResourceUrl}/v1/setores`, setor);
    }
    deletar(id: Number | undefined) {
        return this.httpClient.delete(`${environment.gefalResourceUrl}/v1/setores/${id}`);
    }

    buscarSetorPorId(id: Number | undefined): Observable<Setor> {
        return this.httpClient.get<Setor>(`${environment.gefalResourceUrl}/v1/setores/${id}`);
    }

    atualizar(setor: Setor) {
        return this.httpClient.put(`${environment.gefalResourceUrl}/v1/setores/${setor.id}`, setor);
    }

         findByTerm(term: String, idFeira: Number) {
            const params = new HttpParams()
            .set("nome", term.toString())
            .set("id-feira", idFeira.toString())
            return this.httpClient.get<Setor>(`${environment.gefalResourceUrl}/v1/setores/buscar-nome`, {params});
         }
}
