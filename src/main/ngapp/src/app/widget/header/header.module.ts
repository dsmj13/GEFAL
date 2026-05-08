import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatMenuModule } from "@angular/material/menu";
import { HeaderComponent } from './header.component';
import { IconModule } from '../icon/icon.module';


@NgModule({
  declarations: [
    HeaderComponent
  ],
  imports: [
    CommonModule,
    IconModule,
    MatMenuModule
  ],
  exports:[
    HeaderComponent
  ]
})
export class HeaderModule { }
