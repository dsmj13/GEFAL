import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FeiraComponent } from './feira.component';

describe('FeiraComponent', () => {
  let component: FeiraComponent;
  let fixture: ComponentFixture<FeiraComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ FeiraComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(FeiraComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
