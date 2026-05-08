import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class DocumentoService {

  constructor(private httpClient: HttpClient) { }

  cadastrarDocumentos(files: File[], idProcesso: Number) {
    const formData = new FormData();
    files.forEach(file => formData.append('documentos', file));
    return this.httpClient.post(`${environment.gefalResourceUrl}/documentos?${idProcesso}`, formData, {
      reportProgress: true,
      observe: 'events'
    })
  }
}
