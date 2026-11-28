import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import * as bootstrap from 'bootstrap';
import Swal from 'sweetalert2';
import { ColorService } from '../../services/color.service';
import { Color } from '../../models/color';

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
  selector: 'app-color',
  imports: [RouterModule,CommonModule, ReactiveFormsModule],
  templateUrl: './color.component.html',
  styleUrl: './color.component.css'
})
export class ColorComponent {

      guardarForm!:FormGroup;
      actualizarForm!: FormGroup;
      mensaje:string = "";
    
      constructor(private ColorService: ColorService, private fb:FormBuilder) {
      }
      private inicializarFormularios(): void {
        this.guardarForm = this.fb.group({
        idcolor: [''],
        nombre: ['', Validators.required]
      });
    
      this.actualizarForm = this.fb.group({
        idcolor: [''],
        nombre: ['', Validators.required]
      });
      }
      color: Color[] = [];
      nombreOriginal: string = '';
      
      ngOnInit(){
      this.inicializarFormularios();
      this.consultar();
     }

      limpiarFormulario() {
  this.guardarForm.reset({
    nombre: []
  });
}

  // Limpiar formulario de actualización
limpiarGuardar(): void {

  this.guardarForm.reset({
    idcolor: '',
    nombre: ''

  });

  this.guardarForm.markAsPristine();
  this.guardarForm.markAsUntouched();
}

// Limpiar formulario de actualización
limpiarActualizar(): void {

  this.actualizarForm.reset({
    idcolor: '',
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
         this.ColorService.guardar(this.guardarForm.value).subscribe({
           next: (data) =>{
               this.consultar();
               document.getElementById('cerrarGuardar')?.click();
               this.guardarForm.reset({
              });
         Toast.fire({
        icon: 'success',
        title: 'Color guardado correctamente'
     });},
            error: (error) => {
            console.error('Error al guardar', error);
         ToastError.fire({
         icon: 'error',
         title: 'No se pudo guardar el color',
         text: 'Ocurrió un error al guardar el color.'
       });
           }
         });
         }
       
         consultar(){
         this.ColorService.lista().subscribe({
           next:(data)=>{
             this.color = data;
           },
           error: (err) => {
             console.error('Error al consultar colores:', err);
           }
         });
        }
       
        consultarById(id:number){
         
         this.ColorService.buscarById(id).subscribe({
           next:(data)=>{
             this.nombreOriginal = data.nombre;
             this.actualizarForm.patchValue(data);
           },
           error: (err)=> {
             console.error('Error al consultar color:', err);
           }
         });
        }
       
        actualizar(){
         if (this.actualizarForm.invalid) {
           this.actualizarForm.markAllAsTouched();
           return;
         }
         this.ColorService.actualizar(this.actualizarForm.value).subscribe({
           next: (data) =>{
               this.consultar();
               document.getElementById('cerrarActualizar')?.click();
                 Toast.fire({
             icon: 'success',
             title: 'Color actualizado correctamente'
           });
               },
             error: (error) => {
                 console.error('Error al actualizar', error);
                 ToastError.fire({
         icon: 'error',
         title: 'No se pudo guardar el color',
         text: 'Ocurrió un error al actualizar el color.'
       });
         }
        });
       }
       
       eliminarById(id: number): void {

  Swal.fire({
    title: '¿Eliminar color?',
    text: 'El color será eliminado. ¿Deseas continuar?',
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

      this.ColorService.eliminarById(id).subscribe({
        next: (data) => {

          this.mensaje = data;
          this.consultar();

          Toast.fire({
            icon: 'success',
            title: 'Color eliminado correctamente'
          });
        },

        error: (error) => {

          console.error('Error al eliminar el color:', error);

          ToastError.fire({
            icon: 'error',
            title: 'No se pudo eliminar el color',
            text: error.error?.message ||
                  'Ocurrió un error al eliminar el color.'
          });
        }
      });

    }

  });
}

}
