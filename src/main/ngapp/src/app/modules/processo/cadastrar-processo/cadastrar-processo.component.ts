import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { debounceTime, distinctUntilChanged, Observable, of, switchMap } from 'rxjs';
import { Usuario } from 'src/app/model/usuario';
import { DocumentoService } from 'src/app/shared/services/documento.service';

@Component({
  selector: 'app-cadastrar-processo',
  templateUrl: './cadastrar-processo.component.html',
  styleUrls: ['./cadastrar-processo.component.scss']
})
export class CadastrarProcessoComponent implements OnInit {

  usuariosFiltrados$: Observable<Usuario[]> = of([]);
  usuarioSelecionado?: Usuario;
  processoForm: FormGroup = this.fb.group({
    titulo: new FormControl('', [Validators.required]),
    numeroProcesso: new FormControl('', [Validators.required]),
    dataAbertura: new FormControl('', [Validators.required]),
    honorarios: new FormControl(''),
    idUsuario: new FormControl('')

  })

  constructor(private fb: FormBuilder,
    private documentoService: DocumentoService
  ) { }

  ngOnInit(): void {
    this.usuariosFiltrados$ = this.processoForm.controls['idUsuario'].valueChanges.pipe(
      debounceTime(300),
      distinctUntilChanged(),
      switchMap(value => this.buscarUsuarios(value))
    ) as Observable<Usuario[]>;
  }
  handleFileDrop(event: FileList) {
    var arquivosValidos: File[] = [];
    if (!event || event.length === 0) {
      return;
    }
    Array.from(event).forEach(file => {
      if (file.type.startsWith("image/") || file.type === "application/pdf") {
        arquivosValidos.push(file);
      }
    })
  }

  selecionarUsuario(usuario: Usuario): void {
    this.usuarioSelecionado = usuario;
  }

  displayWith(usuario: Usuario): string {
    return false || '';
  }

  enviarDocumentos(): void {

  }

    buscarUsuarios(email: string): any {
    if (!email || email.length < 3) return of([]);
      return null;
  }

}
