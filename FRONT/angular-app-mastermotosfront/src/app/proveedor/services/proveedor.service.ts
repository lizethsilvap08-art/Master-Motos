import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environments';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Proveedor } from '../models/proveedor';

@Injectable({
  providedIn: 'root'
})
export class ProveedorService {

  private readonly url = environment.apiUrl;

  constructor(private http:HttpClient) { }

  lista(): Observable<Proveedor[]> {
    return this.http.get<Proveedor[]>(`${this.url}proveedor/lista`);
  }

  listaActivas(): Observable<Proveedor[]> {
    return this.http.get<Proveedor[]>(`${this.url}proveedor/listaActivas`);
  }

  buscarById(id:number): Observable<Proveedor>{
    return this.http.get<Proveedor>(`${this.url}proveedor/buscarById?Id=${id}`);
  }

  guardar(proveedor:Proveedor): Observable<string> {
    return this.http.post<string>(`${this.url}proveedor/guardar`, proveedor);
  }

  eliminarById(id:number): Observable<string>{
    return this.http.delete<string>(`${this.url}proveedor/eliminarById?Id=${id}`);
  }

  actualizar(proveedor:Proveedor){
    return this.http.put<Proveedor>(`${this.url}proveedor/actualizar`,proveedor)
  }

  eliminar(id:number){
    return this.http.delete<string>(`${this.url}proveedor/eliminar?Id=${id}`)
  }

}
