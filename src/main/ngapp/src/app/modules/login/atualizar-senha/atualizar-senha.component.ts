import { Component, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Usuario } from 'src/app/model/usuario';
import { AuthService } from 'src/app/shared/services/auth.service';

@Component({
    selector: 'app-atualizar-senha',
    templateUrl: './atualizar-senha.component.html',
    styleUrls: ['./atualizar-senha.component.scss']
})
export class AtualizarSenhaComponent implements OnInit {

    usuario!: Usuario;

    ocultar: Boolean = false;

    loginForm = new FormGroup({
        password: new FormControl('', [Validators.required])
    });



    constructor(private router: Router,
        private authService: AuthService
    ) {
        const navegacao = this.router.getCurrentNavigation();
        this.usuario = navegacao?.extras.state?.['usuario'];
    }

    ngOnInit(): void {
    }


    mostrarSenha() {
        this.ocultar = !this.ocultar;
    }

    atualizar(): void {
        if (this.loginForm.valid) {
            this.usuario.password = this.loginForm.controls['password'].value;
            this.authService.atualizar(this.usuario).subscribe({
                next: (response) => {
                    this.authService.autenticar(this.usuario).subscribe({
                        next: (response) => {
                            sessionStorage.setItem("session", JSON.stringify(response));
                            this.router.navigate(['/inicio']);
                        }
                    });
                }
            });
        }
    }
}
