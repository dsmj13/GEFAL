import { Injectable } from '@angular/core';
import {
    HttpRequest,
    HttpHandler,
    HttpEvent,
    HttpInterceptor,
    HttpErrorResponse
} from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { MatSnackBar } from '@angular/material/snack-bar';
import { NotificacaoService } from 'src/app/shared/services/notificacao.service';

@Injectable()
export class ErrorInterceptor implements HttpInterceptor {

    constructor(private snackBar: MatSnackBar,
        private notificacaoService: NotificacaoService
    ) { }

    intercept(request: HttpRequest<unknown>, next: HttpHandler): Observable<HttpEvent<unknown>> {
        return next.handle(request).pipe(
            catchError((error: HttpErrorResponse) => {
                let errorMessage = 'Ocorreu um erro inesperado no sistema.';

                if (error.error instanceof ErrorEvent) {
                    errorMessage = `Erro: ${error.error.message}`;
                } else {
                    switch (error.status) {
                        case 400:
                            errorMessage = error.error?.message || 'Dados inválidos. Verifique os campos.';
                            break;
                        case 401:
                            errorMessage = 'Sessão expirada ou acesso não autorizado.';
                            break;
                        case 403:
                            errorMessage = 'Você não tem permissão para realizar esta ação.';
                            break;
                        case 404:
                            errorMessage = 'Recurso não encontrado no servidor.';
                            break;
                        case 500:
                            errorMessage = 'Erro interno no servidor. Tente novamente mais tarde.';
                            break;
                    }
                }

                this.notificacaoService.success(errorMessage);
                this.snackBar.open(errorMessage, 'Fechar', {
                    duration: 5000,
                });

                return throwError(() => error);
            })
        );
    }
}
