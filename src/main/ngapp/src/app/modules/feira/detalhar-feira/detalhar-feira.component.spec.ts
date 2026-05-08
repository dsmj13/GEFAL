import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DetalharFeiraComponent } from './detalhar-feira.component';

describe('DetalharFeiraComponent', () => {
  let component: DetalharFeiraComponent;
  let fixture: ComponentFixture<DetalharFeiraComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ DetalharFeiraComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DetalharFeiraComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
