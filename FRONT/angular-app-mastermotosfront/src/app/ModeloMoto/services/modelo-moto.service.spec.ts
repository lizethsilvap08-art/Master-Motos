import { TestBed } from '@angular/core/testing';

import { ModeloMotoService } from './modelo-moto.service';

describe('ModeloMotoService', () => {
  let service: ModeloMotoService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ModeloMotoService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
