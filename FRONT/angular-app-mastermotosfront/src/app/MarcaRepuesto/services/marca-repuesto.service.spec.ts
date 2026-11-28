import { TestBed } from '@angular/core/testing';

import { MarcaRepuestoService } from './marca-repuesto.service';

describe('MarcaRepuestoService', () => {
  let service: MarcaRepuestoService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(MarcaRepuestoService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
