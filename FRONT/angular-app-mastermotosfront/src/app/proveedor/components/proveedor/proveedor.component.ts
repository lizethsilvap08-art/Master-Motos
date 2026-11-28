import { Component } from '@angular/core';
import { MarcaRepuesto } from '../../models/proveedor';
import { Proveedor } from '../../models/proveedor';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import { ProveedorService } from '../../services/proveedor.service';
import * as bootstrap from 'bootstrap';
import { MarcaRepuestoService } from '../../../MarcaRepuesto/services/marca-repuesto.service';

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
  selector: 'app-proveedor',
  imports: [RouterModule,CommonModule, ReactiveFormsModule],
  templateUrl: './proveedor.component.html',
  styleUrl: './proveedor.component.css'
})
export class ProveedorComponent {

   guardarForm!:FormGroup;
    actualizarForm!: FormGroup;
    mensaje:string = "";
  
    constructor(private proveedorService: ProveedorService, private MarcaRepuestoService: MarcaRepuestoService,private fb:FormBuilder) {
    }
    private inicializarFormularios(): void {
        this.guardarForm = this.fb.group({
      idproveedor: [''],
      nombre: ['', Validators.required],
      marcaRespuestos: [[]],
      estado: [true]
    });
  
    this.actualizarForm = this.fb.group({
      idproveedor: [''],
      nombre: ['', Validators.required],
      marcaRespuestos: [[]],
      estado: [true]
    });
    }
    proveedor: Proveedor[] = [];
    marcarepuesto: MarcaRepuesto[] = [];
    nombreOriginal: string = '';
    marcasActualizar: MarcaRepuesto[] = [];
    marcasAsociadasActualizar: MarcaRepuesto[] = [];
    
    ngOnInit(){
    this.inicializarFormularios();
    this.consultarActivas();
    this.MarcaRepuestoService.listaActivas().subscribe({
      next: (data) => {
      this.marcarepuesto = data;
      this.marcasActualizar = data.filter(
      marca => marca.estado
    );
    },
    error: (error) => {
      console.error('Error al consultar marca de repuesto', error);
    }
  });
   }

proveedorSeleccionado: Proveedor | null = null;
verDetalles(prove: Proveedor): void {
  this.proveedorSeleccionado = prove;
}

  seleccionarMarcaRepuesto(marcaRe: MarcaRepuesto) {
      const control = this.guardarForm.get('marcaRespuestos');
  const marcas: MarcaRepuesto[] = control?.value || [];

  const existe = marcas.some(
    (m: MarcaRepuesto) =>
      m.idmarcarepuesto === marcaRe.idmarcarepuesto
  );

  if (existe) {
    control?.setValue(
      marcas.filter(
        (m: MarcaRepuesto) =>
          m.idmarcarepuesto !== marcaRe.idmarcarepuesto
      )
    );
  } else {
    control?.setValue([...marcas, marcaRe]);
  }
   }

esmarcaAsociadaActualizar(marcaRepuesto: MarcaRepuesto): boolean {
  return this.marcasAsociadasActualizar.some(
    p => p.idmarcarepuesto === marcaRepuesto.idmarcarepuesto
  );
}

estaSeleccionadoActualizar(marcaRepuesto: MarcaRepuesto): boolean {
  const marcas = this.actualizarForm.get('marcaRespuestos')?.value || [];

  return this.esmarcaAsociadaActualizar(marcaRepuesto) ||
    marcas.some(
      (p: MarcaRepuesto) =>
        p.idmarcarepuesto === marcaRepuesto.idmarcarepuesto
    );
}

seleccionarMarcaActualizar(marcaRepuesto: MarcaRepuesto): void {

  const marcas = this.actualizarForm.get('marcaRespuestos')?.value || [];

  const existe = marcas.some(
    (p: MarcaRepuesto) =>
      p.idmarcarepuesto === marcaRepuesto.idmarcarepuesto
  );

  if (existe) {
    this.actualizarForm.patchValue({
      marcaRespuestos: marcas.filter(
        (p: MarcaRepuesto) =>
          p.idmarcarepuesto !== marcaRepuesto.idmarcarepuesto
      )
    });
  } else {
    this.actualizarForm.patchValue({
      marcaRespuestos: [...marcas, marcaRepuesto]
    });
  }
}
   
   limpiarFormulario() {
     this.guardarForm.reset({
       marcarepuesto: [],
       estado: true
     });
   }

       // Limpiar formulario de actualización
limpiarGuardar(): void {

  this.guardarForm.reset({
    idproveedor: '',
    nombre: '',
    marcarepuesto:''

  });

  this.guardarForm.markAsPristine();
  this.guardarForm.markAsUntouched();
}

// Limpiar formulario de actualización
limpiarActualizar(): void {

  this.actualizarForm.reset({
    idproveedor: '',
    nombre: '',
    marcarepuesto:''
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
  this.proveedorService.guardar(this.guardarForm.value).subscribe({
    next: (data) => {
      this.consultarActivas();
      document.getElementById('cerrarGuardar')?.click();
      this.guardarForm.reset({
        nombre: '',
        marcaRespuestos: [],
        estado: true
      });
            Toast.fire({
   icon: 'success',
   title: 'Modelo guardado correctamente'
});
    },
    error: (error) => {
      console.error('Error al guardar:', error);
              ToastError.fire({
    icon: 'error',
    title: 'No se pudo guardar el modelo',
    text: 'Ocurrió un error al guardar el modelo.'
  });
    }
  });
    }
  
    consultar(){
    this.proveedorService.lista().subscribe({
      next:(data)=>{
        this.proveedor = data;
      },
      error: (err) => {
        console.error('Error al consultar proveedor:', err);
      }
    });
   }

   consultarActivas(){
     this.proveedorService.listaActivas().subscribe({
       next:(data)=>{
      this.proveedor = data;
    },
    error: (err) => {
      console.error('Error al consultar proveedor:', err);
     }
    });
   }
  
   consultarById(id:number){
    this.proveedorService.buscarById(id).subscribe({
    next: (data) => {
      this.nombreOriginal = data.nombre;

      this.marcasAsociadasActualizar = (data.marcaRespuestos || []).filter(
        marca => marca.estado
      );

      this.marcasActualizar = this.marcarepuesto.filter(
        marca => marca.estado
      );

      this.actualizarForm.patchValue({
        ...data,
        marcaRespuestos: []
      });
    },
    error: (err) => {
      console.error('Error al consultar proveedor:', err);
    }
  });
   }
  
   actualizar(){
    if (this.actualizarForm.invalid) {
      this.actualizarForm.markAllAsTouched();
      return;
    }
    this.proveedorService.actualizar(this.actualizarForm.value).subscribe({
      next: (data) =>{
        this.consultarActivas();
          document.getElementById('cerrarActualizar')?.click();
          this.actualizarForm.reset(
                );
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
    this.proveedorService.eliminar(id).subscribe({
      next: (data) => {
            this.mensaje = data;
            
        },
         error: (error) => {
            console.error('Error al eliminar', error);
    }
    })
  }
  
  eliminar(id: number): void {

  Swal.fire({
    title: '¿Eliminar proveedor?',
    text: 'El proveedor será eliminado. ¿Deseas continuar?',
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

      this.proveedorService.eliminar(id).subscribe({

        next: (data) => {
          this.mensaje = data;
          this.consultarActivas();

          Toast.fire({
            icon: 'success',
            title: 'Proveedor eliminado correctamente'
          });
        },

        error: (error) => {
          console.error('Error al eliminar proveedor:', error);

          ToastError.fire({
            icon: 'error',
            title: 'No se pudo eliminar el proveedor',
            text: error.error?.message ||
                  'Ocurrió un error al eliminar el proveedor.'
          });
        }
      });
    }
  });
}

    }
  
