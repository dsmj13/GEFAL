import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ListarFeiraComponent } from './listar-feira.component';

describe('ListarFeiraComponent', () => {
  let component: ListarFeiraComponent;
  let fixture: ComponentFixture<ListarFeiraComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ListarFeiraComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ListarFeiraComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
