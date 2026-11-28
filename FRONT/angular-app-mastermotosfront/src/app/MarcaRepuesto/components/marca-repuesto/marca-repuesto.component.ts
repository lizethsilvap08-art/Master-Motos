import { Component, ChangeDetectorRef  } from '@angular/core';
import { MarcaRepuesto} from '../../models/marca-repuesto';
import { Proveedor } from '../../models/marca-repuesto';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import { MarcaRepuestoService } from '../../services/marca-repuesto.service';
import Swal from 'sweetalert2';
import { ProveedorService } from '../../../proveedor/services/proveedor.service';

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
  selector: 'app-marca-repuesto',
  imports: [RouterModule,CommonModule, ReactiveFormsModule],
  templateUrl: './marca-repuesto.component.html',
  styleUrl: './marca-repuesto.component.css'
})
export class MarcaRepuestoComponent {

      guardarForm!:FormGroup;
      actualizarForm!: FormGroup;
      mensaje:string = "";
    
      constructor(private MarcaRepuestoService: MarcaRepuestoService, private ProveedorService: ProveedorService, 
        private fb:FormBuilder, private cdr: ChangeDetectorRef) {
      }
      private inicializarFormularios(): void {
        this.guardarForm = this.fb.group({
        idmarcarepuesto: [''],
        nombre: ['', Validators.required],
        proveedor: [, Validators.minLength(1)],
        estado: [true]
      });
    
      this.actualizarForm = this.fb.group({
        idmarcarepuesto: [''],
        nombre: ['', Validators.required],
        proveedor: [, Validators.minLength(1)],
        estado: [true]
      });
      }
      marcaRepuesto: MarcaRepuesto[] = [];
      proveedores: Proveedor[] = [];
      nombreOriginal: string = '';
      proveedoresActualizar: Proveedor[] = [];
      proveedoresAsociadosActualizar: Proveedor[] = [];
      
      ngOnInit(){
      this.inicializarFormularios();
      this.consultarActivas();
      this.ProveedorService.listaActivas().subscribe({
      next: (data) => {
      this.proveedores = data;

      this.proveedoresActualizar = [
    ...data,
    ...this.proveedoresAsociadosActualizar.filter(
      asociado => !data.some(
        p => p.idproveedor === asociado.idproveedor
      )
    )
  ];
    },
    error: (error) => {
      console.error('Error al consultar proveedores', error);
    }
  });
     }

marcaRepuestoSeleccionado: MarcaRepuesto | null = null;
verDetalles(marRe: MarcaRepuesto): void {
  this.marcaRepuestoSeleccionado = null;
  this.cdr.detectChanges();

  this.marcaRepuestoSeleccionado = {
    ...marRe,
    proveedor: [...(marRe.proveedor || [])]
  };

  this.cdr.detectChanges();

}

buscarPorProveedor(idproveedor: number): void {
  this.MarcaRepuestoService.buscarPorProveedor(idproveedor).subscribe({
    next: (data) => {
      this.marcaRepuesto = data;
    },
    error: (error) => {
      console.error('Error al consultar marcas de repuesto por proveedor:', error);
    }
  });
}

seleccionarProveedor(proveedor: Proveedor) {
  const proveedores = this.guardarForm.get('proveedor')?.value || [];
  const existe = proveedores.some(
    (p: Proveedor) => p.idproveedor === proveedor.idproveedor
  );
  if (existe) {
    this.guardarForm.patchValue({
      proveedor: proveedores.filter(
      (p: Proveedor) => p.idproveedor !== proveedor.idproveedor)
  });
  } else{
    this.guardarForm.patchValue({
      proveedor: [...proveedores, proveedor]
    });
  }
}

esProveedorAsociadoActualizar(proveedor: Proveedor): boolean {
  return this.proveedoresAsociadosActualizar.some(
    p => p.idproveedor === proveedor.idproveedor
  );
}

estaSeleccionadoActualizar(proveedor: Proveedor): boolean {
  const proveedores = this.actualizarForm.get('proveedor')?.value || [];

  return this.esProveedorAsociadoActualizar(proveedor) ||
    proveedores.some(
      (p: Proveedor) => p.idproveedor === proveedor.idproveedor
    );
}

seleccionarProveedorActualizar(proveedor: Proveedor): void {

  const proveedores = this.actualizarForm.get('proveedor')?.value || [];

  const existe = proveedores.some(
    (p: Proveedor) => p.idproveedor === proveedor.idproveedor
  );

  if (existe) {
    this.actualizarForm.patchValue({
      proveedor: proveedores.filter(
        (p: Proveedor) => p.idproveedor !== proveedor.idproveedor
      )
    });
  } else {
    this.actualizarForm.patchValue({
      proveedor: [...proveedores, proveedor]
    });
  }
}

limpiarFormulario() {
  this.guardarForm.reset({
    proveedor: [],
    estado: true
  });
}

    // Limpiar formulario de actualización
limpiarGuardar(): void {

  this.guardarForm.reset({
    idmarcarepuesto: '',
    nombre: '',
    proveedor:''

  });

  this.guardarForm.markAsPristine();
  this.guardarForm.markAsUntouched();
}

// Limpiar formulario de actualización
limpiarActualizar(): void {

  this.actualizarForm.reset({
    idmarcarepuesto: '',
    nombre: '',
    proveedor:''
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
  this.MarcaRepuestoService.guardar(this.guardarForm.value).subscribe({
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
  this.MarcaRepuestoService.lista().subscribe({
    next:(data)=>{
      this.marcaRepuesto = data;
  },
  error: (err) => {
    console.error('Error al consultar marcas de repuestos:', err);
  }
  });
  }

  consultarActivas(){
  this.MarcaRepuestoService.listaActivas().subscribe({
    next:(data)=>{
      this.marcaRepuesto = data;
    },
  error: (err) => {
    console.error('Error al consultar marcas de repuestos:', err);
  }
  });
  }
    
  consultarById(id:number){
   this.MarcaRepuestoService.buscarById(id).subscribe({
    next:(data)=>{
      this.nombreOriginal = data.nombre;

      this.proveedoresAsociadosActualizar = (data.proveedor || []).filter(
        p => p.estado
      );

      this.proveedoresActualizar = this.proveedores.filter(
        p => p.estado
      );

      this.actualizarForm.patchValue({
        ...data,
        proveedor: []
      });
  },
  error: (err)=> {
    console.error('Error al consultar marca de repuesto:', err);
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
  this.MarcaRepuestoService.actualizar(this.actualizarForm.value).subscribe({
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
  this.MarcaRepuestoService.eliminar(id).subscribe({
    next: (data) => {
      this.mensaje = data;
      this.consultar();
  },
  error: (error) => {
    console.error('Error al eliminar', error);
  }
  })
  }

  eliminar(id: number): void {

  Swal.fire({
    title: '¿Eliminar marca de repuesto?',
    text: 'La marca de repuesto será eliminada. ¿Deseas continuar?',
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

      this.MarcaRepuestoService.eliminar(id).subscribe({

        next: (data) => {

          this.mensaje = data;
          this.consultarActivas();

          Toast.fire({
            icon: 'success',
            title: 'Marca de repuesto eliminada correctamente'
          });
        },

        error: (error) => {

          console.error('Error al eliminar la marca de repuesto:', error);

          ToastError.fire({
            icon: 'error',
            title: 'No se pudo eliminar la marca de repuesto',
            text: error.error?.message ||
                  'Ocurrió un error al eliminar la marca de repuesto.'
          });
        }

      });

    }

  });
}

}
