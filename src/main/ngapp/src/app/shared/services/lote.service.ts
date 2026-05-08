import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Lote } from 'src/app/model/lote';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class LoteService {


     constructor(private httpClient: HttpClient) { }

     cadastrarLote(lote: Lote): Observable<any> {
         return this.httpClient.post(`${environment.gefalResourceUrl}/v1/lotes`, lote);
     }
     deletar(id: Number | undefined) {
         return this.httpClient.delete(`${environment.gefalResourceUrl}/v1/lotes/${id}`);
     }

     buscarLotePorId(id: Number | undefined): Observable<Lote> {
         return this.httpClient.get<Lote>(`${environment.gefalResourceUrl}/v1/lotes/${id}`);
     }

     findByTerm(term: String, setorId: Number) {
        const params = new HttpParams()
        .set("nome", term.toString())
        .set("setor-id", setorId.toString())
        return this.httpClient.get<Lote>(`${environment.gefalResourceUrl}/v1/lotes/buscar-numero`, {params});
     }

         atualizar(lote: Lote) {
             return this.httpClient.put(`${environment.gefalResourceUrl}/v1/lotes/${lote.id}`, lote);
         }
}
