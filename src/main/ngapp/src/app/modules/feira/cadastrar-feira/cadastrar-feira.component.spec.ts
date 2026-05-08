import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CadastrarFeiraComponent } from './cadastrar-feira.component';

describe('CadastrarFeiraComponent', () => {
  let component: CadastrarFeiraComponent;
  let fixture: ComponentFixture<CadastrarFeiraComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CadastrarFeiraComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CadastrarFeiraComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
