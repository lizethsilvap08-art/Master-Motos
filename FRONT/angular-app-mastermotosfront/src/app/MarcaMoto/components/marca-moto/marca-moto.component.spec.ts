import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MarcaMotoComponent } from './marca-moto.component';

describe('MarcaMotoComponent', () => {
  let component: MarcaMotoComponent;
  let fixture: ComponentFixture<MarcaMotoComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MarcaMotoComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MarcaMotoComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
