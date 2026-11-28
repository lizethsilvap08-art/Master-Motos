export class TipoProducto {
    idtipoproducto!:number;
    nombre!:string;
    categoria!: Categoria[];
}
export class Categoria {
    idCategoria!:number;
    nombre!:string;
    estado!:boolean;
}
