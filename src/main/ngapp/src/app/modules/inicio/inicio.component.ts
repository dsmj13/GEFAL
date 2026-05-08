import { Component, OnInit } from '@angular/core';
import { AuthService } from 'src/app/shared/services/auth.service';

@Component({
  selector: 'app-inicio',
  templateUrl: './inicio.component.html',
  styleUrls: ['./inicio.component.scss']
})
export class InicioComponent implements OnInit {

    usuario!: String | null;

  constructor(
    private authService: AuthService
  ) { }

  ngOnInit(): void {
    this.usuario = this.authService.getUserUpn();
  }

  editarPessoa(){}
}
