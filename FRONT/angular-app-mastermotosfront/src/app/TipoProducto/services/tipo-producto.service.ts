import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environments';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { TipoProducto } from '../models/tipo-producto';

@Injectable({
  providedIn: 'root'
})
export class TipoProductoService {

    private readonly url = environment.apiUrl;
  
    constructor(private http:HttpClient) { }
  
    lista(): Observable<TipoProducto[]> {
      return this.http.get<TipoProducto[]>(`${this.url}tipoProducto/lista`);
    }
  
    buscarById(id:number): Observable<TipoProducto>{
      return this.http.get<TipoProducto>(`${this.url}tipoProducto/buscarById?Id=${id}`);
    }

    buscarPorCategoria(idcategoria: number): Observable<TipoProducto[]> {
      return this.http.get<TipoProducto[]>(`${this.url}tipoProducto/buscarPorCategoria?idcategoria=${idcategoria}`);
    }
  
    guardar(tipoProducto:TipoProducto): Observable<string> {
      return this.http.post<string>(`${this.url}tipoProducto/guardar`, tipoProducto);
    }
  
    eliminarById(id:number): Observable<string>{
      return this.http.delete<string>(`${this.url}tipoProducto/eliminarById?Id=${id}`);
    }
  
    actualizar(tipoProducto:TipoProducto){
      return this.http.put<TipoProducto>(`${this.url}tipoProducto/actualizar`,tipoProducto)
    }

}
