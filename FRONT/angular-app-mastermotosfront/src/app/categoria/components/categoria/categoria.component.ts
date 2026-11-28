import { Component } from '@angular/core';
import { TipoProducto } from '../../models/categoria';
import { Categoria } from '../../models/categoria';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import { CategoriaService } from '../../../categoria/services/categoria.service';
import * as bootstrap from 'bootstrap';
import Swal from 'sweetalert2';
import { TipoProductoService } from '../../../TipoProducto/services/tipo-producto.service';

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
  selector: 'app-categoria',
  imports: [RouterModule,CommonModule, ReactiveFormsModule],
  templateUrl: './categoria.component.html',
  styleUrl: './categoria.component.css'
})
export class CategoriaComponent {

  guardarForm!:FormGroup;
  actualizarForm!: FormGroup;
  mensaje:string = "";

  constructor(private categoriaService: CategoriaService, private TipoProductoService: TipoProductoService,
    private fb:FormBuilder) {
  }
  private inicializarFormularios(): void {
    this.guardarForm = this.fb.group({
    idCategoria: [''],
    nombre: ['', Validators.required],
    estado: [true]
  });

  this.actualizarForm = this.fb.group({
    idCategoria: [''],
    nombre: ['', Validators.required],
    estado: [true]
  });
  }
  tipoProducto: TipoProducto[]=[];
  categoria: Categoria[] = [];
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

categSeleccionado: Categoria | null = null;
verDetalles(tipo: Categoria): void {
  this.categSeleccionado = tipo;}
  guardar(){
  if (this.guardarForm.invalid) {
    this.guardarForm.markAllAsTouched();
    return;
  }
  this.guardarForm.patchValue({
    estado: true
  });
  this.categoriaService.guardar(this.guardarForm.value).subscribe({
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
  this.categoriaService.lista().subscribe({
    next:(data)=>{
      this.categoria = data;
    },
    error: (err) => {
      console.error('Error al consultar categorias:', err);
    }
  });
 }

  consultarActivas(){
  this.categoriaService.listaActivas().subscribe({
    next:(data)=>{
      this.categoria = data;
    },
    error: (err) => {
      console.error('Error al consultar categorias:', err);
    }
  });
 }

 consultarById(id:number){
  
  this.categoriaService.buscarById(id).subscribe({
    next:(data)=>{
      this.nombreOriginal = data.nombre;
      this.actualizarForm.patchValue(data);
    },
    error: (err)=> {
      console.error('Error al consultar categoria:', err);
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
  this.categoriaService.actualizar(this.actualizarForm.value).subscribe({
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
  this.categoriaService.eliminarById(id).subscribe({
    next: (data) => {
          this.mensaje = data;
          this.consultarActivas();
      },
       error: (error) => {
          console.error('Error al eliminar', error);
  }
  })
}

// Desactivar categoría
eliminar(id: number): void {

  Swal.fire({
    title: '¿Eliminar categoría?',
    text: 'La categoría será eliminada. ¿Deseas continuar?',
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

      this.categoriaService.eliminar(id).subscribe({
        next: (data) => {

          this.mensaje = data;
          this.consultarActivas();

          Toast.fire({
            icon: 'success',
            title: 'Categoría eliminar correctamente'
          });
        },

        error: (error) => {

          console.error('Error al eliminar la categoría:', error);

          ToastError.fire({
            icon: 'error',
            title: 'No se pudo eliminar la categoría',
            text: error.error?.message ||
                  'Ocurrió un error al eliminar la categoría.'
          });
        }
      });

    }

  });
}
  }

