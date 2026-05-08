import { Injectable } from '@angular/core';
import {
    HttpRequest,
    HttpHandler,
    HttpEvent,
    HttpInterceptor
} from '@angular/common/http';
import { finalize, Observable } from 'rxjs';
import { AuthService } from 'src/app/shared/services/auth.service';
import { NgxSpinnerService } from 'ngx-spinner';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {

    private requisicoesAtivas = 0;

    constructor(private authService: AuthService,
        private spinner: NgxSpinnerService
    ) { }

    intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
        if (this.requisicoesAtivas === 0) {
            this.spinner.show();
        }
        this.requisicoesAtivas++;
        let requestToForward = req;

        const isViaCep = req.url.includes('viacep.com.br');

        if (!isViaCep && !this.authService.isTokenExpired()) {
            requestToForward = req.clone({ withCredentials: true });
        }

        return next.handle(requestToForward).pipe(
            finalize(() => {
                this.requisicoesAtivas--;
                if (this.requisicoesAtivas <= 0) {
                    this.requisicoesAtivas = 0;
                    this.spinner.hide();
                }
            })
        );
    }
}

