import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import { ModeloMotoService } from '../../services/modelo-moto.service';
import { MarcaMotoService } from '../../../MarcaMoto/services/marca-moto.service';
import { MarcaMoto, ModeloMoto } from '../../models/modelo-moto';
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
  selector: 'app-modelo-moto',
  imports: [RouterModule,CommonModule, ReactiveFormsModule],
  templateUrl: './modelo-moto.component.html',
  styleUrl: './modelo-moto.component.css'
})
export class ModeloMotoComponent {

  guardarForm!:FormGroup;
        actualizarForm!: FormGroup;
        mensaje:string = "";
      
        constructor(private ModeloMotoService: ModeloMotoService, 
          private MarcaMotoService: MarcaMotoService, private fb:FormBuilder) {
        }
        private inicializarFormularios(): void {
          this.guardarForm = this.fb.group({
          idmodelomoto: [''],
          nombre: ['', Validators.required],
          marcaMoto: [, Validators.required],
          estado: [true]
        });
      
        this.actualizarForm = this.fb.group({
          idmodelomoto: [''],
          nombre: ['', Validators.required],
          marcaMoto: [, Validators.required],
          estado: [true]
        });
        }
        modeloMoto: ModeloMoto[] = [];
        marcaMoto: MarcaMoto[] = [];
        nombreOriginal: string = '';
        
        
        ngOnInit(){
        this.inicializarFormularios();
        this.consultarActivas();
        this.MarcaMotoService.listaActivas().subscribe({
        next: (data) => {
        this.marcaMoto = data;
      },
      error: (error) => {
        console.error('Error al consultar marcas de motos', error);
      }
    });
       }

       buscarPorMarcaMoto(idmarcamoto: number): void {
  this.ModeloMotoService.buscarPorMarcaMoto(idmarcamoto).subscribe({
    next: (data) => {
      this.modeloMoto = data;
    },
    error: (error) => {
      console.error('Error al consultar modelos de moto por marca:', error);
    }
  });
}

seleccionarMarcaMoto(marcaMoto: MarcaMoto): void {
  this.guardarForm.patchValue({
    marcaMoto: marcaMoto
  });
}
  
  limpiarFormulario() {
    this.guardarForm.reset({
      marcamoto: [],
      estado: true
    });
  }

    // Limpiar formulario de actualización
limpiarGuardar(): void {

  this.guardarForm.reset({
    idmodelomoto: '',
    nombre: '',
    marcaMoto: ''

  });

  this.guardarForm.markAsPristine();
  this.guardarForm.markAsUntouched();
}

// Limpiar formulario de actualización
limpiarActualizar(): void {

  this.actualizarForm.reset({
    idmodelomoto: '',
    nombre: '',
    marcaMoto: ''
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
    this.ModeloMotoService.guardar(this.guardarForm.value).subscribe({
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
    this.ModeloMotoService.lista().subscribe({
      next:(data)=>{
        this.modeloMoto = data;
    },
    error: (err) => {
      console.error('Error al consultar modelos de motos:', err);
    }
    });
    }
  
    consultarActivas(){
    this.ModeloMotoService.listaActivas().subscribe({
      next:(data)=>{
        this.modeloMoto = data;
      },
    error: (err) => {
      console.error('Error al consultar modelos de motos:', err);
    }
    });
    }
      
    consultarById(id:number){
    this.ModeloMotoService.buscarById(id).subscribe({
      next:(data)=>{
        this.nombreOriginal = data.nombre;
        this.actualizarForm.patchValue(data);
    },
    error: (err)=> {
      console.error('Error al consultar modelo de moto:', err);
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
    this.ModeloMotoService.actualizar(this.actualizarForm.value).subscribe({
      next: (data) =>{
        this.consultarActivas();
        document.getElementById('cerrarActualizar')?.click();
        this.actualizarForm.reset({
        estado: true
    });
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
    this.ModeloMotoService.eliminar(id).subscribe({
      next: (data) => {
        this.mensaje = data;
        this.consultar();
    },
    error: (error) => {
      console.error('Error al eliminar', error);
    }
    });
    }
  
    eliminar(id: number): void {

  Swal.fire({
    title: '¿Eliminar modelo de moto?',
    text: 'El modelo de moto será eliminado. ¿Deseas continuar?',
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

      this.ModeloMotoService.eliminar(id).subscribe({

        next: (data) => {

          this.mensaje = data;
          this.consultarActivas();

          Toast.fire({
            icon: 'success',
            title: 'Modelo de moto eliminado correctamente'
          });
        },

        error: (error) => {

          console.error('Error al eliminar el modelo de moto:', error);

          ToastError.fire({
            icon: 'error',
            title: 'No se pudo eliminar el modelo de moto',
            text: error.error?.message ||
                  'Ocurrió un error al eliminar el modelo de moto.'
          });
        }

      });

    }

  });
}

}
