import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { InicioRoutingModule } from './inicio-routing.module';
import { InicioComponent } from './inicio.component';
import { HeaderModule } from 'src/app/widget/header/header.module';
import { BaseModule } from 'src/app/widget/base/base.module';
import { MatButtonModule } from '@angular/material/button';


@NgModule({
  declarations: [
    InicioComponent
  ],
  imports: [
    CommonModule,
    InicioRoutingModule,
    HeaderModule,
    BaseModule,
    MatButtonModule
  ]
})
export class InicioModule { }
