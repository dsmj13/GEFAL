import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DetalharSetorComponent } from './detalhar-setor.component';

describe('DetalharSetorComponent', () => {
  let component: DetalharSetorComponent;
  let fixture: ComponentFixture<DetalharSetorComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ DetalharSetorComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DetalharSetorComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
