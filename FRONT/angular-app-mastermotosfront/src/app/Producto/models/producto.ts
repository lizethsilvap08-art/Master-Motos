import { Categoria } from '../../categoria/models/categoria';
import { TipoProducto } from '../../TipoProducto/models/tipo-producto';
import { Proveedor } from '../../proveedor/models/proveedor';
import { MarcaRepuesto } from '../../MarcaRepuesto/models/marca-repuesto';
import { ModeloMoto, MarcaMoto } from '../../ModeloMoto/models/modelo-moto';
import { Color } from '../../Color/models/color';
import { Posicion } from '../../Posicion/models/posicion';

export class Producto {
    idProducto!: number;
    codigoProducto!: string;
    categoria!: Categoria;
    tipoProducto!: TipoProducto;
    precioEntrada!: number;
    precioSalida!: number;
    cantidad!: number;
    cantidadMinima!: number;
    proveedor!: Proveedor;
    marcaRepuesto!: MarcaRepuesto;
    modeloMoto!: ModeloMoto;
    medidas!: string;
    color!: Color;
    posicion!: Posicion;
    descripcion!: string;
    estado!: boolean;
}