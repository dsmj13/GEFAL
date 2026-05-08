import { TestBed } from '@angular/core/testing';

import { FeiraService } from './feira.service';

describe('FeiraService', () => {
  let service: FeiraService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(FeiraService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
