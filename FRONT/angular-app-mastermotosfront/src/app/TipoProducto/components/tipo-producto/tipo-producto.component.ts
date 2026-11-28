import { Component } from '@angular/core';
import { TipoProductoService } from '../../services/tipo-producto.service';
import { TipoProducto } from '../../models/tipo-producto';
import { Categoria } from '../../models/tipo-producto';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import * as bootstrap from 'bootstrap';
import Swal from 'sweetalert2';
import { CategoriaService } from '../../../categoria/services/categoria.service';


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
  selector: 'app-tipo-producto',
  imports: [RouterModule, CommonModule, ReactiveFormsModule],
  templateUrl: './tipo-producto.component.html',
  styleUrl: './tipo-producto.component.css'
})
export class TipoProductoComponent {

  guardarForm!:FormGroup;
          actualizarForm!: FormGroup;
          mensaje:string = "";
        
          constructor(private TipoProductoService: TipoProductoService, 
            private CategoriaService: CategoriaService,private fb:FormBuilder) {
          }
          private inicializarFormularios(): void {
            this.guardarForm = this.fb.group({
            idtipoproducto: [''],
            nombre: ['', Validators.required],
            categoria: [, Validators.required]
          });
        
          this.actualizarForm = this.fb.group({
            idtipoproducto: [''],
            nombre: ['', Validators.required],
            categoria: [, Validators.required]
          });
          }
          tipoProducto: TipoProducto[] = [];
          categoria: Categoria[] = [];
          nombreOriginal: string = '';
          categoriasActualizar: Categoria[] = [];
          categoriasAsociadasActualizar: Categoria[] = [];
          
          ngOnInit(){
          this.inicializarFormularios();
          this.consultar();
          this.CategoriaService.listaActivas().subscribe({
        next: (data) => {
        this.categoria = data;
        this.categoriasActualizar = data;
      },
      error: (error) => {
        console.error('Error al consultar categorias', error);
      }
    });
         }
  
  limpiarFormulario() {
    this.guardarForm.reset({
    nombre: '',
    categoria: []
  });
  }

    // Limpiar formulario de actualización
limpiarGuardar(): void {

  this.guardarForm.reset({
    idtipoproducto: '',
    nombre: '',
    categoria:[]

  });

  this.guardarForm.markAsPristine();
  this.guardarForm.markAsUntouched();
}

// Limpiar formulario de actualización
limpiarActualizar(): void {

  this.actualizarForm.reset({
    idtipoproducto: '',
    nombre: '',
    categoria:[]
  });

  this.actualizarForm.markAsPristine();
  this.actualizarForm.markAsUntouched();
}

         guardar(){
if (this.guardarForm.invalid) {
    this.guardarForm.markAllAsTouched();
    return;
  }

  const tipoProducto: TipoProducto = this.guardarForm.value;

  console.log('Datos que se envían:', tipoProducto);

  this.TipoProductoService.guardar(tipoProducto).subscribe({
    next: (data) => {
      this.consultar();
      document.getElementById('cerrarGuardar')?.click();

      Toast.fire({
        icon: 'success',
        title: 'Tipo de producto guardado correctamente'
      });
    },
    error: (error) => {
      console.error('Error al guardar', error);

      ToastError.fire({
        icon: 'error',
        title: 'No se pudo guardar el tipo de producto',
        text: 'Ocurrió un error al guardar el tipo de producto.'
      });
    }
  });
             }

             buscarPorCategoria(idcategoria: number): void {
  this.TipoProductoService.buscarPorCategoria(idcategoria).subscribe({
    next: (data) => {
      this.tipoProducto = data;
    },
    error: (error) => {
      console.error('Error al consultar tipos de producto por categoría:', error);
    }
  });
}

tipoProSeleccionado: TipoProducto | null = null;
verDetalles(tipo: TipoProducto): void {
  this.tipoProSeleccionado = tipo;
}

  seleccionarMarcaRepuesto(categ: Categoria) {
  const control = this.guardarForm.get('categoria');
  const categorias: Categoria[] = control?.value || [];

  const existe = categorias.some(
    (m: Categoria) => m.idCategoria === categ.idCategoria
  );

  if (existe) {
    control?.setValue(
      categorias.filter(
        (m: Categoria) => m.idCategoria !== categ.idCategoria
      )
    );
  } else {
    control?.setValue([...categorias, categ]);
  }
   }

esCategoriaAsociadaActualizar(categoria: Categoria): boolean {
  return this.categoriasAsociadasActualizar.some(
    c => c.idCategoria === categoria.idCategoria
  );
}

estaSeleccionadaActualizar(categoria: Categoria): boolean {
  const categorias = this.actualizarForm.get('categoria')?.value || [];

  return this.esCategoriaAsociadaActualizar(categoria) ||
    categorias.some(
      (c: Categoria) => c.idCategoria === categoria.idCategoria
    );
}

seleccionarCategoriaActualizar(categoria: Categoria): void {

  const categorias = this.actualizarForm.get('categoria')?.value || [];

  const existe = categorias.some(
    (c: Categoria) => c.idCategoria === categoria.idCategoria
  );

  if (existe) {
    this.actualizarForm.patchValue({
      categoria: categorias.filter(
        (c: Categoria) => c.idCategoria !== categoria.idCategoria
      )
    });
  } else {
    this.actualizarForm.patchValue({
      categoria: [...categorias, categoria]
    });
  }
}
           
             consultar(){
              
             this.TipoProductoService.lista().subscribe({
               next:(data)=>{
                console.log('Tipos de producto recibidos:', data);
                 this.tipoProducto = data;
               },
               error: (err) => {
                 console.error('Error al consultar tipo de producto:', err);
               }
             });
            }
           
            consultarById(id:number){
             
             this.TipoProductoService.buscarById(id).subscribe({
    next: (data) => {

      this.nombreOriginal = data.nombre;

      this.categoriasAsociadasActualizar = (data.categoria || []).filter(
        categoria => categoria.estado
      );

      this.categoriasActualizar = this.categoria.filter(
        categoria => categoria.estado
      );

      this.actualizarForm.patchValue({
        ...data,
        categoria: []
      });
    },
    error: (err) => {
      console.error('Error al consultar tipo de producto:', err);
    }
  });
            }
           
            actualizar(){
             if (this.actualizarForm.invalid) {
               this.actualizarForm.markAllAsTouched();
               return;
             }
             this.TipoProductoService.actualizar(this.actualizarForm.value).subscribe({
               next: (data) =>{
                   this.consultar();
                   document.getElementById('cerrarActualizar')?.click();
                     Toast.fire({
                 icon: 'success',
                 title: 'Tipo de producto actualizado correctamente'
               });
                   },
                 error: (error) => {
                     console.error('Error al actualizar', error);
                     ToastError.fire({
             icon: 'error',
             title: 'No se pudo guardar el tipo de producto',
             text: 'Ocurrió un error al actualizar el tipo de producto.'
           });
             }
            });
           }
           
eliminarById(id: number): void {

  Swal.fire({
    title: '¿Eliminar tipo producto?',
    text: 'El tipo producto será eliminado. ¿Deseas continuar?',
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

      this.TipoProductoService.eliminarById(id).subscribe({

        next: (data) => {

          this.mensaje = data;
          this.consultar();

          Toast.fire({
            icon: 'success',
            title: 'Tipo producto eliminado correctamente'
          });
        },

        error: (error) => {

          console.error('Error al eliminar el tipo producto:', error);

          ToastError.fire({
            icon: 'error',
            title: 'No se pudo eliminar el tipo producto',
            text: error.error?.message ||
                  'Ocurrió un error al eliminar el tipo producto.'
          });
        }

      });

    }

  });
}

}
