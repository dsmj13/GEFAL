import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Usuario } from 'src/app/model/usuario';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private _usuario!: Usuario;

  private _token!: String;

  private _refreshToken!: String;

  private _ExpireIn!: Number;

  constructor(private httpClient: HttpClient) { }

  public autenticar(usuario: Usuario): Observable<any> {
    return this.httpClient.post(environment.gefalResourceUrl.concat('/v1/auth/token'), usuario);
  }

  public validarTokenConvite(token: string): Observable<Usuario> {
    return this.httpClient.get<Usuario>(`${environment.gefalResourceUrl}/v1/auth/validar-convite?token=${token}`)
  }
   public cadastrar(usuario: Usuario): Observable<any> {
    return this.httpClient.post(environment.gefalResourceUrl.concat('/v1/auth/cadastrar'), usuario);
  }
  public logarGoogle(token: any){
    return this.httpClient.post(`${environment.gefalResourceUrl}/v1/auth/google`, {"token": token})
  }

  public atualizar(usuario: Usuario) {
    return this.httpClient.put(environment.gefalResourceUrl.concat(`/v1/auth/atualizar/${usuario.id}`), usuario);
  }

  hasRole(role: string): Boolean | undefined {
    return this.getUserGroups().includes(role);
  }

  logout(): void {
    sessionStorage.clear();

  }

  public getDecodedToken(): any {
    const sessionStr = sessionStorage.getItem('session');

    if (!sessionStr) return null;

    try {
      const session = JSON.parse(sessionStr);
      const token = session.access_token; // Ajuste para 'access_token' se necessário

      if (!token) return null;

      const base64Url = token.split('.')[1];

      const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');

      const jsonPayload = decodeURIComponent(
        window.atob(base64)
          .split('')
          .map((c) => '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2))
          .join('')
      );

      return JSON.parse(jsonPayload);
    } catch (error) {
      console.error("Falha ao decodificar o token:", error);
      return null;
    }
  }

  public getUserUpn(): string | null {
    const payload = this.getDecodedToken();
    return payload ? payload.upn : null;
  }

  private getUserGroups(): string[] {
    const payload = this.getDecodedToken();
    if (!payload) return [];

    // O Quarkus/Keycloak costuma enviar em 'groups', mas verifique seu token
    return payload.groups || payload.roles || [];
  }

  public isTokenExpired(): boolean {
    const payload = this.getDecodedToken();
    if (!payload || !payload.exp) return true;

    const expirationDate = payload.exp * 1000;
    return Date.now() >= expirationDate;
  }
}
