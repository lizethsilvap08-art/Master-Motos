import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import * as bootstrap from 'bootstrap';
import Swal from 'sweetalert2';
import { PosicionService } from '../../services/posicion.service';
import { Posicion } from '../../models/posicion';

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
  selector: 'app-posicion',
  imports: [RouterModule, CommonModule, ReactiveFormsModule],
  templateUrl: './posicion.component.html',
  styleUrl: './posicion.component.css'
})
export class PosicionComponent {

  guardarForm!:FormGroup;
        actualizarForm!: FormGroup;
        mensaje:string = "";
      
        constructor(private PosicionService: PosicionService, private fb:FormBuilder) {
        }
        private inicializarFormularios(): void {
          this.guardarForm = this.fb.group({
          idposicion: [''],
          nombre: ['', Validators.required]
        });
      
        this.actualizarForm = this.fb.group({
          idposicion: [''],
          nombre: ['', Validators.required]
        });
        }
        posicion: Posicion[] = [];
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
    idposicion: '',
    nombre: ''

  });

  this.guardarForm.markAsPristine();
  this.guardarForm.markAsUntouched();
}

// Limpiar formulario de actualización
limpiarActualizar(): void {

  this.actualizarForm.reset({
    idposicion: '',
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
           this.PosicionService.guardar(this.guardarForm.value).subscribe({
             next: (data) =>{
                 this.consultar();
                 document.getElementById('cerrarGuardar')?.click();
           Toast.fire({
          icon: 'success',
          title: 'Posicion guardado correctamente'
       });
                 },
                 error: (error) => {
                 console.error('Error al guardar', error);
           ToastError.fire({
           icon: 'error',
           title: 'No se pudo guardar el posicion',
           text: 'Ocurrió un error al guardar la posicion.'
         });
             }
           });
           }
         
           consultar(){
           this.PosicionService.lista().subscribe({
             next:(data)=>{
               this.posicion = data;
             },
             error: (err) => {
               console.error('Error al consultar posiciones:', err);
             }
           });
          }
         
          consultarById(id:number){
           
           this.PosicionService.buscarById(id).subscribe({
             next:(data)=>{
               this.nombreOriginal = data.nombre;
               this.actualizarForm.patchValue(data);
             },
             error: (err)=> {
               console.error('Error al consultar posicion:', err);
             }
           });
          }
         
          actualizar(){
           if (this.actualizarForm.invalid) {
             this.actualizarForm.markAllAsTouched();
             return;
           }
           this.PosicionService.actualizar(this.actualizarForm.value).subscribe({
             next: (data) =>{
                 this.consultar();
                 document.getElementById('cerrarActualizar')?.click();
                   Toast.fire({
               icon: 'success',
               title: 'Posicion actualizado correctamente'
             });
                 },
               error: (error) => {
                   console.error('Error al actualizar', error);
                   ToastError.fire({
           icon: 'error',
           title: 'No se pudo guardar la posicion',
           text: 'Ocurrió un error al actualizar la posicion.'
         });
           }
          });
         }
         
eliminarById(id: number): void {

  Swal.fire({
    title: '¿Eliminar posición?',
    text: 'La posición será eliminada. ¿Deseas continuar?',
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

      this.PosicionService.eliminarById(id).subscribe({

        next: (data) => {

          this.mensaje = data;
          this.consultar();

          Toast.fire({
            icon: 'success',
            title: 'Posición eliminada correctamente'
          });
        },

        error: (error) => {

          console.error('Error al eliminar la posición:', error);

          ToastError.fire({
            icon: 'error',
            title: 'No se pudo eliminar la posición',
            text: error.error?.message ||
                  'Ocurrió un error al eliminar la posición.'
          });
        }

      });

    }

  });
}

}
