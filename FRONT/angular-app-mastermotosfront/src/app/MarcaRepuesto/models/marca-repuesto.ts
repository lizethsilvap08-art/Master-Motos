export class MarcaRepuesto {

    idmarcarepuesto!:number;
    nombre!:string;
    estado!:boolean;
    proveedor!: Proveedor[];
}
export class Proveedor {
    idproveedor!:number;
    nombre!:string;
    estado!:boolean;
}
