import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MarcaRepuestoComponent } from './marca-repuesto.component';

describe('MarcaRepuestoComponent', () => {
  let component: MarcaRepuestoComponent;
  let fixture: ComponentFixture<MarcaRepuestoComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MarcaRepuestoComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MarcaRepuestoComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
