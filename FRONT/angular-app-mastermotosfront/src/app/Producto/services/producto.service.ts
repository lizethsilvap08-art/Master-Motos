import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environments';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Producto } from '../models/producto';

@Injectable({
  providedIn: 'root'
})
export class ProductoService {

    private readonly url = environment.apiUrl;
      
    constructor(private http:HttpClient) { }


  lista(): Observable<Producto[]> {
    return this.http.get<Producto[]>(`${this.url}producto/lista`);
  }

  listaActivas(): Observable<Producto[]> {
    return this.http.get<Producto[]>(`${this.url}producto/listaActivas`);
  }

  buscarById(id: number): Observable<Producto> {
    return this.http.get<Producto>(`${this.url}producto/buscarById?Id=${id}`);
  }

  guardar(producto: Producto): Observable<Producto> {
    return this.http.post<Producto>(`${this.url}producto/guardar`, producto);
  }

  actualizar(producto: Producto): Observable<Producto> {
    return this.http.put<Producto>(`${this.url}producto/actualizar`, producto);
  }

  eliminarById(id: number): Observable<string> {
    return this.http.delete<string>(`${this.url}producto/eliminarById?Id=${id}`);
  }

  eliminar(id:number):Observable<string>{
    return this.http.delete<string>(`${this.url}producto/eliminar?Id=${id}`)
  }
}
