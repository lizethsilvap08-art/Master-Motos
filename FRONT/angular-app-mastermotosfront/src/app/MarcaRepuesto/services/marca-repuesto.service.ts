import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environments';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MarcaRepuesto } from '../models/marca-repuesto';

@Injectable({
  providedIn: 'root'
})
export class MarcaRepuestoService {

    private readonly url = environment.apiUrl;
  
    constructor(private http:HttpClient) { }
  
    lista(): Observable<MarcaRepuesto[]> {
      return this.http.get<MarcaRepuesto[]>(`${this.url}marcaRespuesto/lista`);
    }

    listaActivas(): Observable<MarcaRepuesto[]> {
      return this.http.get<MarcaRepuesto[]>(`${this.url}marcaRespuesto/listaActivas`);
    }

    buscarPorProveedor(idproveedor: number): Observable<MarcaRepuesto[]> {
      return this.http.get<MarcaRepuesto[]>(`${this.url}marcaRespuesto/buscarPorProveedor?idproveedor=${idproveedor}`);
    }
  
    buscarById(id:number): Observable<MarcaRepuesto>{
      return this.http.get<MarcaRepuesto>(`${this.url}marcaRespuesto/buscarById?Id=${id}`);
    }
  
    guardar(marcaRe:MarcaRepuesto): Observable<string> {
      return this.http.post<string>(`${this.url}marcaRespuesto/guardar`, marcaRe);
    }
  
    eliminarById(id:number): Observable<string>{
      return this.http.delete<string>(`${this.url}marcaRespuesto/eliminarById?Id=${id}`);
    }
  
    actualizar(marcaRe:MarcaRepuesto){
      return this.http.put<MarcaRepuesto>(`${this.url}marcaRespuesto/actualizar`,marcaRe)
    }

    eliminar(id:number){
      return this.http.delete<string>(`${this.url}marcaRespuesto/eliminar?Id=${id}`)
    }
}
