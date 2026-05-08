import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { MediaMatcher } from '@angular/cdk/layout';
import { NestedTreeControl } from '@angular/cdk/tree';
import { ArrayDataSource } from '@angular/cdk/collections';
import { animate, state, style, transition, trigger } from '@angular/animations';
import { Router } from '@angular/router';
import { AuthService } from 'src/app/shared/services/auth.service';

@Component({
  selector: 'app-base',
  templateUrl: './base.component.html',
  styleUrls: ['./base.component.scss'],
  animations: [
    trigger('slideVertical', [
      state(
        '*',
        style({
          height: 0
        })
      ),
      state(
        'show',
        style({
          height: '*'
        })
      ),
      transition('* => *', [animate('300ms cubic-bezier(0.25, 0.8, 0.25, 1)')])
    ])
  ]
})
export class BaseComponent implements OnInit {
  mobileQuery: MediaQueryList;
  dataSource!: ArrayDataSource<SideNavResource>;
  hasChild = (_: number, node: SideNavResource) => !!node.child && node.child.length > 0;

  private _mobileQueryListener: () => void;

  treeControl = new NestedTreeControl<SideNavResource>(node => node.child);

  constructor(private router: Router, changeDetectorRef: ChangeDetectorRef, media: MediaMatcher,
    private authService: AuthService
  ) {
    this.mobileQuery = media.matchMedia('(max-width: 600px)');
    this._mobileQueryListener = () => changeDetectorRef.detectChanges();
    this.mobileQuery.addListener(this._mobileQueryListener,);
  }

  ngOnInit(): void {
    this.montarDataSource()
  }

  selecionarItem(node: SideNavResource): void {
    if (node.route !== null) {
      this.router.navigate([node.route])
    }
  }

logout(): void {
    this.authService.logout();
    this.router.navigate(['/login'])

}

inicio(){
    this.router.navigate(['/inicio'])
}

  montarDataSource(): void {
   if(this.authService.hasRole("ORGANIZADOR")) {
    this.montarDataSourceOrganizador()
   } else if(this.authService.hasRole("FEIRANTE")){
    this.montarDataSourceFeirante()
   }
  }
   montarDataSourceOrganizador(): void {
    this.dataSource = new ArrayDataSource([{
      name: 'Feiras',
      expandable: true,
      isExpanded: false,
      child: [
        {
          name: 'cadastrar',
          route: './feiras/cadastrar',
          expandable: false,
          isExpanded: false

        }, {
          name: 'listar',
          route: './feiras/listar',
          expandable: false,
          isExpanded: false
        }
      ]
    }, {
      name: 'Feirantes',
      expandable: true,
      isExpanded: false,
      child: [{
        name: 'Cadastrar',
        route: './feirantes/cadastrar',
        expandable: false,
        isExpanded: false
      }, {
        name: 'listar',
        route: './feirantes/listar',
        expandable: false,
        isExpanded: false
      }
      ]
    }])
  }

 montarDataSourceFeirante(): void {
    this.dataSource = new ArrayDataSource([{
      name: 'Produtos',
      expandable: true,
      isExpanded: false,
      child: [
        {
          name: 'cadastrar',
          route: './feiras/cadastrar',
          expandable: false,
          isExpanded: false

        }, {
          name: 'listar',
          route: './feiras/listar',
          expandable: false,
          isExpanded: false
        }
      ]
    }])
  }
}

interface SideNavResource {
  name: string;
  expandable: boolean;
  route?: string;
  isExpanded?: boolean;
  child?: SideNavResource[];
}
