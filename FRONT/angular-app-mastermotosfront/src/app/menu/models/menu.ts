export interface Submodulo {
    idsubmodulo: number;
    nombre: string;
    ruta: string;
    estado: boolean;
  }
  
  export interface Modulo {
    idmodulo: number;
    nombre: string;
    estado: boolean;
    submodulos: Submodulo[];
  
    // Esta propiedad no viene del backend, es solo para mostrar/ocultar en el frontend
    expandido?: boolean;
  }
  
  