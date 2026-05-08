import { Component, Input, OnInit, ViewChild } from '@angular/core';
import { MatIcon } from '@angular/material/icon';

@Component({
  selector: 'app-icon',
  templateUrl: './icon.component.html',
  styleUrls: ['./icon.component.scss']
})
export class IconComponent implements OnInit {

  @ViewChild(MatIcon)
  matIcon!: MatIcon;
  @Input()
  icone!: string;
  @Input() tipo: TipoIcone = 'mat';
  @Input()
  size!: String;

  constructor() {}

  ngOnInit(): void {

  }
}

export type TipoIcone = 'mat' | 'fas' | 'svg';
