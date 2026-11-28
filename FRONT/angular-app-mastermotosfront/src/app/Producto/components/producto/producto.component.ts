import { Component, AfterViewInit } from '@angular/core';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import {FormBuilder,FormGroup,Validators,ReactiveFormsModule} from '@angular/forms';
import * as bootstrap from 'bootstrap';
import Swal from 'sweetalert2';
import { Producto } from '../../models/producto';
import { Categoria } from '../../../categoria/models/categoria';
import { TipoProducto } from '../../../TipoProducto/models/tipo-producto';
import { Proveedor } from '../../../proveedor/models/proveedor';
import { MarcaRepuesto } from '../../../MarcaRepuesto/models/marca-repuesto';
import { MarcaMoto } from '../../../MarcaMoto/models/marca-moto';
import { ModeloMoto } from '../../../ModeloMoto/models/modelo-moto';
import { Color } from '../../../Color/models/color';
import { Posicion } from '../../../Posicion/models/posicion';
import { ProductoService } from '../../services/producto.service';
import { CategoriaService } from '../../../categoria/services/categoria.service';
import { TipoProductoService } from '../../../TipoProducto/services/tipo-producto.service';
import { ProveedorService } from '../../../proveedor/services/proveedor.service';
import { MarcaRepuestoService } from '../../../MarcaRepuesto/services/marca-repuesto.service';
import { MarcaMotoService } from '../../../MarcaMoto/services/marca-moto.service';
import { ModeloMotoService } from '../../../ModeloMoto/services/modelo-moto.service';
import { ColorService } from '../../../Color/services/color.service';
import { PosicionService } from '../../../Posicion/services/posicion.service';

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
  selector: 'app-producto',
  imports: [RouterModule, CommonModule, ReactiveFormsModule],
  templateUrl: './producto.component.html',
  styleUrl: './producto.component.css'
})
export class ProductoComponent {

  guardarForm!: FormGroup;
  actualizarForm!: FormGroup;

  mensaje: string = '';

  // Listas de productos
  producto: Producto[] = [];

  // Listas de entidades
  categorias: Categoria[] = [];
  tiposProducto: TipoProducto[] = [];
  proveedores: Proveedor[] = [];
  marcasRepuesto: MarcaRepuesto[] = [];
  marcasMoto: MarcaMoto[] = [];
  modelosMoto: ModeloMoto[] = [];
  colores: Color[] = [];
  posiciones: Posicion[] = [];

  // Producto seleccionado para detalles
  productoSeleccionado: Producto | null = null;

  constructor(
    private productoService: ProductoService,
    private categoriaService: CategoriaService,
    private tipoProductoService: TipoProductoService,
    private proveedorService: ProveedorService,
    private marcaRepuestoService: MarcaRepuestoService,
    private marcaMotoService: MarcaMotoService,
    private modeloMotoService: ModeloMotoService,
    private colorService: ColorService,
    private posicionService: PosicionService,
    private fb: FormBuilder
  ) { }

  // Inicializar formularios
  private inicializarFormularios(): void {

    this.guardarForm = this.fb.group({
      idProducto: [''],
      codigoProducto: ['', Validators.required],
      categoria: [null, Validators.required],
      tipoProducto: [null, Validators.required],
      precioEntrada: [null, [Validators.required, Validators.min(0.01)]],
      precioSalida: [null, [Validators.required, Validators.min(0.01)]],
      cantidad: [null, [Validators.required, Validators.min(0)]],
      cantidadMinima: [null, [Validators.required, Validators.min(0)]],
      proveedor: [null, Validators.required],
      marcaRepuesto: [null, Validators.required],
      marcaMoto: [null, Validators.required],
      modeloMoto: [null, Validators.required],
      medidas: [''],
      color: [null, Validators.required],
      posicion: [null, Validators.required],
      descripcion: [''],
      estado: [true]
    });

this.actualizarForm = this.fb.group({
  idProducto: ['', Validators.required],
  codigoProducto: ['', Validators.required],
  precioEntrada: [null, [Validators.required, Validators.min(0.01)]],
  precioSalida: [null, [Validators.required, Validators.min(0.01)]],
  cantidad: [0, [Validators.required, Validators.min(0)]],
  cantidadMinima: [0, [Validators.required, Validators.min(0)]],
  medidas: [''],
  descripcion: ['']
});
  }

  ngOnInit(): void {
    this.inicializarFormularios();
    this.consultarActivas();
    this.consultarEntidades();
  }
  // Limpiar formulario de actualización
limpiarActualizar(): void {

  this.actualizarForm.reset({
    idProducto: '',
    codigoProducto: '',
    precioEntrada: null,
    precioSalida: null,
    cantidad: 0,
    cantidadMinima: 0,
    medidas: '',
    descripcion: ''
  });

  this.actualizarForm.markAsPristine();
  this.actualizarForm.markAsUntouched();
}

  // Limpiar formulario de actualización
limpiarGuardar(): void {

  this.guardarForm.reset({
    idProducto: '',
    codigoProducto: '',
    precioEntrada: null,
    precioSalida: null,
    cantidad: null,
    cantidadMinima: null,
    medidas: '',
    descripcion: '',
    categoria: null,
    tipoProducto: null,
    proveedor: null,
    marcaRepuesto: null,
    marcaMoto: null,
    modeloMoto: null,
    color: null,
    posicion: null,

  });

  this.guardarForm.markAsPristine();
  this.guardarForm.markAsUntouched();
}

  compararPorId(a: any, b: any): boolean {
  if (a === b) {
    return true;
  }
  if (!a || !b) {
    return false;
  }
  const propiedades = [
    'idCategoria',
    'idtipoproducto',
    'idproveedor',
    'idmarcarepuesto',
    'idmarcamoto',
    'idmodelomoto',
    'idcolor',
    'idposicion'
  ];
  const propiedad = propiedades.find(
    id => a[id] !== undefined || b[id] !== undefined
  );
  if (propiedad) {
    return a[propiedad] === b[propiedad];
  }
  return false;
}

  // Consultar listas para los formularios
  consultarEntidades(): void {

    this.categoriaService.listaActivas().subscribe({
      next: (data) => {
        this.categorias = data;
      },
      error: (error) => {
        console.error('Error al consultar categorías:', error);
      }
    });

    this.proveedorService.listaActivas().subscribe({
      next: (data) => {
        this.proveedores = data;
      },
      error: (error) => {
        console.error('Error al consultar proveedores:', error);
      }
    });

    this.marcaMotoService.listaActivas().subscribe({
      next: (data) => {
        this.marcasMoto = data;
      },
      error: (error) => {
        console.error('Error al consultar marcas de moto:', error);
      }
    });

    this.colorService.lista().subscribe({
      next: (data) => {
        this.colores = data;
      },
      error: (error) => {
        console.error('Error al consultar colores:', error);
      }
    });

    this.posicionService.lista().subscribe({
      next: (data) => {
        this.posiciones = data;
      },
      error: (error) => {
        console.error('Error al consultar posiciones:', error);
      }
    });
  }

  // Filtrar tipos de producto según categoría
  cargarTiposPorCategoria(): void {

    const categoria: Categoria | null =
      this.guardarForm.get('categoria')?.value;

    this.guardarForm.patchValue({
      tipoProducto: null
    });

    this.tiposProducto = [];

    if (categoria) {
      this.tipoProductoService.buscarPorCategoria(
        categoria.idCategoria
      ).subscribe({
        next: (data) => {
          this.tiposProducto = data;
        },
        error: (error) => {
          console.error('Error al consultar tipos de producto:', error);
        }
      });
    }
  }

  // Filtrar marcas de repuesto según proveedor
  cargarMarcasPorProveedor(): void {

    const proveedor: Proveedor | null =
      this.guardarForm.get('proveedor')?.value;

    this.guardarForm.patchValue({
      marcaRepuesto: null
    });

    this.marcasRepuesto = [];

    if (proveedor) {
      this.marcaRepuestoService.buscarPorProveedor(
        proveedor.idproveedor
      ).subscribe({
        next: (data) => {
          this.marcasRepuesto = data;
        },
        error: (error) => {
          console.error('Error al consultar marcas de repuesto:', error);
        }
      });
    }
  }

  buscarProducto: string = '';

get productosFiltrados(): Producto[] {

  const texto = this.buscarProducto.toLowerCase().trim();

  if (texto === '') {
    return this.producto;
  }

  return this.producto.filter(prod => {

    const valores = [
      prod.codigoProducto,
      prod.tipoProducto?.nombre,
      prod.marcaRepuesto?.nombre,
      prod.modeloMoto?.nombre,
      prod.categoria?.nombre,
      prod.proveedor?.nombre,
      prod.color?.nombre,
      prod.posicion?.nombre,
      prod.medidas,
      prod.descripcion,
      prod.cantidad,
      prod.cantidadMinima,
      prod.precioEntrada,
      prod.precioSalida
    ];

    return valores.some(valor =>
      String(valor ?? '').toLowerCase().includes(texto)
    );

  });
}

  // Filtrar modelos según marca de moto
  cargarModelosPorMarca(): void {

    const marcaMoto: MarcaMoto | null =
      this.guardarForm.get('marcaMoto')?.value;

    this.guardarForm.patchValue({
      modeloMoto: null
    });

    this.modelosMoto = [];

    if (marcaMoto) {
      this.modeloMotoService.buscarPorMarcaMoto(
        marcaMoto.idmarcamoto
      ).subscribe({
        next: (data) => {
          this.modelosMoto = data;
        },
        error: (error) => {
          console.error('Error al consultar modelos de moto:', error);
        }
      });
    }
  }

  // Métodos de filtros para actualización
  cargarTiposActualizar(): void {

    const categoria: Categoria | null =
      this.actualizarForm.get('categoria')?.value;

    this.actualizarForm.patchValue({
      tipoProducto: null
    });

    this.tiposProducto = [];

    if (categoria) {
      this.tipoProductoService.buscarPorCategoria(
        categoria.idCategoria
      ).subscribe({
        next: (data) => {
          this.tiposProducto = data;
        },
        error: (error) => {
          console.error('Error al consultar tipos de producto:', error);
        }
      });
    }
  }

  cargarMarcasActualizar(): void {

    const proveedor: Proveedor | null =
      this.actualizarForm.get('proveedor')?.value;

    this.actualizarForm.patchValue({
      marcaRepuesto: null
    });

    this.marcasRepuesto = [];

    if (proveedor) {
      this.marcaRepuestoService.buscarPorProveedor(
        proveedor.idproveedor
      ).subscribe({
        next: (data) => {
          this.marcasRepuesto = data;
        },
        error: (error) => {
          console.error('Error al consultar marcas:', error);
        }
      });
    }
  }

  cargarModelosActualizar(): void {

    const marcaMoto: MarcaMoto | null =
      this.actualizarForm.get('marcaMoto')?.value;

    this.actualizarForm.patchValue({
      modeloMoto: null
    });

    this.modelosMoto = [];

    if (marcaMoto) {
      this.modeloMotoService.buscarPorMarcaMoto(
        marcaMoto.idmarcamoto
      ).subscribe({
        next: (data) => {
          this.modelosMoto = data;
        },
        error: (error) => {
          console.error('Error al consultar modelos:', error);
        }
      });
    }
  }

  // Guardar producto
  guardar(): void {

    if (this.guardarForm.invalid) {
      this.guardarForm.markAllAsTouched();
      return;
    }

    const datos = this.guardarForm.value;

    if (Number(datos.precioSalida) <= Number(datos.precioEntrada)) {
      ToastError.fire({
        icon: 'error',
        title: 'Precio de salida inválido',
        text: 'El precio de salida debe ser mayor que el precio de entrada.'
      });
      return;
    }

    const producto: Producto = {
      ...datos,
      marcaMoto: undefined
    };

    this.productoService.guardar(producto).subscribe({
      next: (data) => {
        this.consultarActivas();

        document.getElementById('cerrarGuardar')?.click();

        this.limpiarFormulario();

        Toast.fire({
          icon: 'success',
          title: 'Producto guardado correctamente'
        });
      },
      error: (error) => {
        console.error('Error al guardar producto:', error);

        ToastError.fire({
          icon: 'error',
          title: 'No se pudo guardar el producto',
          text: error.error?.message || 'Ocurrió un error al guardar el producto.'
        });
      }
    });
  }

alertas() {

  Toast.fire({
    icon: 'success',
    title: 'Producto guardado correctamente'
  });

  setTimeout(() => {
    ToastError.fire({
      icon: 'error',
      title: 'No se pudo guardar el producto',
      text: 'Ocurrió un error al guardar el producto.'
    });
  }, 1800);

}

  // Consultar todos los productos
  consultar(): void {

    this.productoService.lista().subscribe({
      next: (data) => {
        this.producto = data;
      },
      error: (error) => {
        console.error('Error al consultar productos:', error);
      }
    });
  }

  // Consultar productos activos
  consultarActivas(): void {

    this.productoService.listaActivas().subscribe({
      next: (data) => {
        this.producto = data;
      },
      error: (error) => {
        console.error('Error al consultar productos:', error);
      }
    });
  }

  // Consultar producto por ID
  consultarById(id: number): void {

  console.log('ID del producto seleccionado:', id);

  this.productoService.buscarById(id).subscribe({
    next: (data) => {

      console.log('Producto consultado:', data);

      this.actualizarForm.patchValue({
        idProducto: data.idProducto ?? data.idProducto,
        codigoProducto: data.codigoProducto ?? data.codigoProducto,
        precioEntrada: data.precioEntrada,
        precioSalida: data.precioSalida,
        cantidad: data.cantidad,
        cantidadMinima: data.cantidadMinima,
        medidas: data.medidas,
        descripcion: data.descripcion
      });

      console.log('Datos cargados en el formulario:', this.actualizarForm.value);
    },
    error: (error) => {
      console.error('Error al consultar producto:', error);

      ToastError.fire({
        icon: 'error',
        title: 'No se pudo consultar el producto',
        text: error.error?.message || 'Ocurrió un error al consultar el producto.'
      });
    }
  });
  }

  // Asignar datos al formulario de actualización
  private asignarDatosActualizar(
    data: Producto,
    marcaMoto: MarcaMoto | null
  ): void {

    this.actualizarForm.patchValue({
      ...data,
      marcaMoto: marcaMoto
    });
  }

  // Actualizar producto
  actualizar(): void {

    console.log('SE EJECUTÓ EL BOTÓN ACTUALIZAR');

    if (this.actualizarForm.invalid) {
      this.actualizarForm.markAllAsTouched();
      return;
    }

    const datos = this.actualizarForm.value;

    if (Number(datos.precioSalida) <= Number(datos.precioEntrada)) {
      ToastError.fire({
        icon: 'error',
        title: 'Precio de salida inválido',
        text: 'El precio de salida debe ser mayor que el precio de entrada.'
      });
      return;
    }

    console.log('Datos del formulario:', datos);
console.log('Formulario válido:', this.actualizarForm.valid);

    const producto: Producto = {
      ...datos,
      marcaMoto: undefined
    };

    console.log('Producto que se enviará:', producto);
    this.productoService.actualizar(producto).subscribe({
      next: (data) => {
        console.log('RESPUESTA DEL BACKEND:', data);

        this.consultarActivas();

        document.getElementById('cerrarActualizar')?.click();

        this.actualizarForm.reset();

        Toast.fire({
          icon: 'success',
          title: 'Producto actualizado correctamente'
        });
      },
      error: (error) => {
        console.error('Error al actualizar producto:', error);

        ToastError.fire({
          icon: 'error',
          title: 'No se pudo actualizar el producto',
          text: error.error?.message || 'Ocurrió un error al actualizar el producto.'
        });
      }
    });
  }

  // Mostrar detalles
  verDetalles(producto: Producto): void {
    this.productoSeleccionado = producto;
  }

  // Desactivar producto
  eliminar(id: number): void {

  Swal.fire({
    title: '¿Eliminar producto?',
    text: 'El producto será eliminado. ¿Deseas continuar?',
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

      this.productoService.eliminar(id).subscribe({
        next: (data) => {

          this.mensaje = data;
          this.consultarActivas();

          Toast.fire({
            icon: 'success',
            title: 'Producto eliminado correctamente'
          });
        },
        error: (error) => {
          console.error('Error al eliminar producto:', error);

          ToastError.fire({
            icon: 'error',
            title: 'No se pudo eliminar el producto',
            text: error.error?.message || 'Ocurrió un error al eliminar el producto.'
          });
        }
      });

    }

  });
}

  // Limpiar formulario de registro
  limpiarFormulario(): void {

    this.guardarForm.reset({
      idProducto: '',
      codigoProducto: '',
      categoria: null,
      tipoProducto: null,
      precioEntrada: null,
      precioSalida: null,
      cantidad: 0,
      cantidadMinima: 0,
      proveedor: null,
      marcaRepuesto: null,
      marcaMoto: null,
      modeloMoto: null,
      medidas: '',
      color: null,
      posicion: null,
      descripcion: '',
      estado: true
    });

    this.tiposProducto = [];
    this.marcasRepuesto = [];
    this.modelosMoto = [];
  }

}

