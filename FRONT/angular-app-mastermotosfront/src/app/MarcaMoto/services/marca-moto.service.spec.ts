import { TestBed } from '@angular/core/testing';

import { MarcaMotoService } from './marca-moto.service';

describe('MarcaMotoService', () => {
  let service: MarcaMotoService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(MarcaMotoService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
