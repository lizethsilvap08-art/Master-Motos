import { Component } from '@angular/core';
import { MarcaMoto } from '../../models/marca-moto';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import { MarcaMotoService } from '../../services/marca-moto.service';
import * as bootstrap from 'bootstrap';
import Swal from 'sweetalert2';

const Toast = Swal.mixin({
  toast: true,
  position: 'top-end',
  showConfirmButton: false,
  timer: 1500,
  timerProgressBar: true,
  background: '#dcfce7',
  color: '#166534',
  iconColor: '#198754'
});

const ToastError = Swal.mixin({
  toast: true,
  position: 'top-end',
  showConfirmButton: false,
  timer: 1500,
  timerProgressBar: true,
  background: '#fee2e2',
  color: '#991b1b',
  iconColor: '#dc3545'
});

@Component({
  selector: 'app-marca-moto',
  imports: [RouterModule,CommonModule, ReactiveFormsModule],
  templateUrl: './marca-moto.component.html',
  styleUrl: './marca-moto.component.css'
})
export class MarcaMotoComponent {

    guardarForm!:FormGroup;
    actualizarForm!: FormGroup;
    mensaje:string = "";
  
    constructor(private MarcaMotoService: MarcaMotoService, private fb:FormBuilder) {
    }
    private inicializarFormularios(): void {
      this.guardarForm = this.fb.group({
      idmarcamoto: [''],
      nombre: ['', Validators.required],
      estado: [true]
    });
  
    this.actualizarForm = this.fb.group({
      idmarcamoto: [''],
      nombre: ['', Validators.required],
      estado: [true]
    });
    }
    marcaMoto: MarcaMoto[] = [];
    nombreOriginal: string = '';
    
    ngOnInit(){
    this.inicializarFormularios();
    this.consultarActivas();
   }
   limpiarFormulario() {
  this.guardarForm.reset({
    nombre: []
  });
}

  // Limpiar formulario de actualización
limpiarGuardar(): void {

  this.guardarForm.reset({
    idmarcamoto: '',
    nombre: ''

  });

  this.guardarForm.markAsPristine();
  this.guardarForm.markAsUntouched();
}

// Limpiar formulario de actualización
limpiarActualizar(): void {

  this.actualizarForm.reset({
    idmarcamoto: '',
    nombre: ''
  });

  this.actualizarForm.markAsPristine();
  this.actualizarForm.markAsUntouched();
}
  
    guardar(){
    if (this.guardarForm.invalid) {
      this.guardarForm.markAllAsTouched();
      return;
    }
    this.guardarForm.patchValue({
      estado: true
    });
    this.MarcaMotoService.guardar(this.guardarForm.value).subscribe({
      next: (data) =>{
          this.consultarActivas();
          document.getElementById('cerrarGuardar')?.click();
                this.guardarForm.reset({
                estado: true
                });
    Toast.fire({
   icon: 'success',
   title: 'Modelo guardado correctamente'
});
          },
          error: (error) => {
          console.error('Error al guardar', error);
    ToastError.fire({
    icon: 'error',
    title: 'No se pudo guardar el modelo',
    text: 'Ocurrió un error al guardar el modelo.'
  });
      }
    });
    }
  
    consultar(){
    this.MarcaMotoService.lista().subscribe({
      next:(data)=>{
        this.marcaMoto = data;
      },
      error: (err) => {
        console.error('Error al consultar marcas de motos:', err);
      }
    });
   }

  consultarActivas(){
  this.MarcaMotoService.listaActivas().subscribe({
    next:(data)=>{
      this.marcaMoto = data;
    },
    error: (err) => {
      console.error('Error al consultar marcas de motos:', err);
    }
  });
 }
  
   consultarById(id:number){
    
    this.MarcaMotoService.buscarById(id).subscribe({
      next:(data)=>{
        this.nombreOriginal = data.nombre;
        this.actualizarForm.patchValue(data);
      },
      error: (err)=> {
        console.error('Error al consultar marca de moto:', err);
      }
    });
   }
  
   actualizar(){
    if (this.actualizarForm.invalid) {
      this.actualizarForm.markAllAsTouched();
      return;
    }
    this.actualizarForm.patchValue({
      estado: true
    });
    this.MarcaMotoService.actualizar(this.actualizarForm.value).subscribe({
      next: (data) =>{
          this.consultarActivas();
          document.getElementById('cerrarActualizar')?.click();
          this.actualizarForm.reset({
            estado: true});
            Toast.fire({
        icon: 'success',
        title: 'Modelo actualizado correctamente'
      });
          },
        error: (error) => {
            console.error('Error al actualizar', error);
            ToastError.fire({
    icon: 'error',
    title: 'No se pudo guardar el modelo',
    text: 'Ocurrió un error al actualizar el modelo.'
  });
    }
   });
  }
  
  eliminarById(id:number){
    this.MarcaMotoService.eliminar(id).subscribe({
      next: (data) => {
            this.mensaje = data;
            this.consultarActivas();
        },
         error: (error) => {
            console.error('Error al eliminar', error);
    }
    })
  }

  eliminar(id: number): void {

  Swal.fire({
    title: '¿Eliminar marca de moto?',
    text: 'La marca de moto será eliminada. ¿Deseas continuar?',
    icon: 'warning',

    showCancelButton: true,
    confirmButtonText: 'Sí, eliminar',
    cancelButtonText: 'Cancelar',

    confirmButtonColor: '#C83D48',
    cancelButtonColor: '#6C757D',

    reverseButtons: true,
    focusCancel: true,

    allowOutsideClick: false,
    allowEscapeKey: false,

    customClass: {
      popup: 'modal-confirmacion',
      title: 'titulo-confirmacion',
      confirmButton: 'btn-confirmar-eliminar',
      cancelButton: 'btn-cancelar-eliminar'
    }

  }).then((resultado) => {

    if (resultado.isConfirmed) {

      this.MarcaMotoService.eliminar(id).subscribe({
        next: (data) => {

          this.mensaje = data;
          this.consultarActivas();

          Toast.fire({
            icon: 'success',
            title: 'Marca de moto eliminada correctamente'
          });
        },

        error: (error) => {

          console.error('Error al eliminar la marca de moto:', error);

          ToastError.fire({
            icon: 'error',
            title: 'No se pudo eliminar la marca de moto',
            text: error.error?.message ||
                  'Ocurrió un error al eliminar la marca de moto.'
          });
        }
      });

    }

  });
}

}
