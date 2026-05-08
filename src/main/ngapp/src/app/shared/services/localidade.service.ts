import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class LocalidadeService {

  constructor(private httpClient: HttpClient) { }

  public buscarEnderecoPorCep(cep: String): Observable<any> {
    return this.httpClient.get(`https://viacep.com.br/ws/${cep}/json/`, {withCredentials: false})
  }
}
