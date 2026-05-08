import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { IconComponent } from './icon.component';
import { MatIconModule, MatIconRegistry } from '@angular/material/icon';
import { DomSanitizer } from '@angular/platform-browser';



@NgModule({
  declarations: [
    IconComponent
  ],
  imports: [
    CommonModule, MatIconModule
  ],
  exports: [IconComponent]
})
export class IconModule {
  constructor(
    private matIconRegistry: MatIconRegistry,
    private domSanitizer: DomSanitizer
  ) {

    const icons = [
      {
        nome: 'icon_whatsapp', rota: 'assets/images/whatsapp-icon.svg'
      },
      {
        nome: 'icon_gefal_logo', rota: 'assets/images/gefal-icon.svg'
      },
    {
      nome:'icon_no_color_google', rota: 'assets/images/icon-google-no-color.svg'
    }]

    icons.forEach(icon => {
      this.matIconRegistry.addSvgIcon(
        icon.nome,
        this.domSanitizer.bypassSecurityTrustResourceUrl(
          icon.rota
        )
      );
    });
  }
}
