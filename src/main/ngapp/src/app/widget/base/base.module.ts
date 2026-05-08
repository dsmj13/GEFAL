import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BaseComponent } from './base.component';
import { MatSidenavModule } from "@angular/material/sidenav";
import { MatListModule } from "@angular/material/list";
import { HeaderModule } from '../header/header.module';
import { IconModule } from '../icon/icon.module';
import { CdkTreeModule } from '@angular/cdk/tree'
import { MatButtonModule } from '@angular/material/button';



@NgModule({
  declarations: [
    BaseComponent
  ],
  imports: [
    CommonModule,
    MatSidenavModule,
    MatListModule,
    HeaderModule,
    IconModule,
    CdkTreeModule,
    MatButtonModule

  ],
  exports: [
    BaseComponent
  ]
})
export class BaseModule { }
