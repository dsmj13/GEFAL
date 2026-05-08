import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Feira } from 'src/app/model/feira';
import { environment } from 'src/environments/environment';

@Injectable({
    providedIn: 'root'
})
export class FeiraService {


      constructor(private httpClient: HttpClient) { }

      cadastrarFeira(feira: Feira): Observable<any> {
          return this.httpClient.post(`${environment.gefalResourceUrl}/v1/feiras`, feira);
      }

      listarPaginado(page: Number,
          size: Number, sortField: string, sortOrder: String, id?: Number, nome?: String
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

          return this.httpClient.get(`${environment.gefalResourceUrl}/v1/feiras`, { params });
      }

      deletar(id: Number | undefined) {
          return this.httpClient.delete(`${environment.gefalResourceUrl}/v1/feiras/${id}`);
      }

      buscarFeiraPorId(id: Number | undefined): Observable<Feira> {
          return this.httpClient.get<Feira>(`${environment.gefalResourceUrl}/v1/feiras/${id}`);
      }

      editar(feira: Feira){
          return this.httpClient.put(`${environment.gefalResourceUrl}/v1/feiras/${feira.id}`, feira);
      }

           findByTerm(term: String, id: Number) {
              const params = new HttpParams()
              .set("nome", term.toString());
              return this.httpClient.get<Feira>(`${environment.gefalResourceUrl}/v1/feiras/buscar-nome`, {params});
           }
}
