import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CriarOrganizadorComponent } from './criar-organizador.component';

describe('CriarOrganizadorComponent', () => {
  let component: CriarOrganizadorComponent;
  let fixture: ComponentFixture<CriarOrganizadorComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CriarOrganizadorComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CriarOrganizadorComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
