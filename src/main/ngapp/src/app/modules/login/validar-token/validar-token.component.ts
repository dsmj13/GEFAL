import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Route, Router } from '@angular/router';
import { AuthService } from 'src/app/shared/services/auth.service';

@Component({
  selector: 'app-validar-token',
  templateUrl: './validar-token.component.html',
  styleUrls: ['./validar-token.component.scss']
})
export class ValidarTokenComponent implements OnInit {

  tokenConvite!: string;

  constructor(private route: ActivatedRoute,
    private router: Router,
    private authService: AuthService
  ) { }

  ngOnInit(): void {
   const token = String(this.route.snapshot.paramMap.get('token'));
   this.validarTokenConvite(token);
  }

  validarTokenConvite(token: String) {
    this.authService.validarTokenConvite(token.toString()).subscribe({
      next: (response)=> {
        this.router.navigate([`/login/${response.id}/atualizar-senha`],
            {
                state: {
                    usuario: response
                }
            }
        )
      }
    })
  }
}
