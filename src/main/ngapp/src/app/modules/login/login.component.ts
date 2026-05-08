import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Usuario } from 'src/app/model/usuario';
import { AuthService } from 'src/app/shared/services/auth.service';
import { environment } from 'src/environments/environment';

declare var google: any;

@Component({
    selector: 'app-login',
    templateUrl: './login.component.html',
    styleUrls: ['./login.component.scss']
})
export class LoginComponent implements OnInit {

    ocultar: Boolean = false;

    mostrarSenha() {
        this.ocultar = !this.ocultar;
    }

    loginForm: FormGroup = this.formBuilder.group({
        email: new FormControl('', [Validators.required]),
        password: new FormControl('', [Validators.required])
    });

    constructor(
        private formBuilder: FormBuilder,
        private authService: AuthService,
        private route: ActivatedRoute,
        private router: Router
    ) { }

    ngOnInit(): void {
        google.accounts.id.initialize({
            client_id: environment.client_id,
            callback: (response: any) => this.handleGoogleLogin(response)
        });

        //   google.accounts.id.renderButton(
        //     document.getElementById("login-google"),
        //     {
        //     theme: "outline", // 'outline' é o mais minimalista
        //     size: "medium",
        //     type: "icon",
        //     shape: "circle"
        //   }
        //   );

    }



    logar() {
        if (this.loginForm.valid) {
            const usuario: Usuario = this.loginForm.getRawValue();
            this.authService.autenticar(usuario).subscribe({
                next: (response) => {
                    sessionStorage.setItem("session", JSON.stringify(response));
                    this.router.navigate(['/inicio']);
                },
                error: (error) => {
                    console.log(error);
                }
            });
        }
    }

    logarComGoogle() {
        google.accounts.id.prompt();
    }

    handleGoogleLogin(response: any) {
        const idToken = response.credential;
        this.authService.logarGoogle(idToken).subscribe({
            next: (response) => {
                sessionStorage.setItem("session", JSON.stringify(response));
                this.router.navigate(['/inicio']);
            },
            error: (error) => {
                console.log(error);
            }
        });
    }
}
