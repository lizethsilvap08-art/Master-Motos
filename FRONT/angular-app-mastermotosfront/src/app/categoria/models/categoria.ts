export class Categoria {
    idCategoria!:number;
    nombre!:string;
    estado!:boolean;
    tipoProducto!: TipoProducto[];
}
export class TipoProducto {
    idtipoproducto!:number;
    nombre!:string;
}
