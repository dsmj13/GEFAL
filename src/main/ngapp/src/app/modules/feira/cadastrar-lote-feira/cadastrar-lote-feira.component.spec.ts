import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CadastrarLoteFeiraComponent } from './cadastrar-lote-feira.component';

describe('CadastrarLoteFeiraComponent', () => {
  let component: CadastrarLoteFeiraComponent;
  let fixture: ComponentFixture<CadastrarLoteFeiraComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CadastrarLoteFeiraComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CadastrarLoteFeiraComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
