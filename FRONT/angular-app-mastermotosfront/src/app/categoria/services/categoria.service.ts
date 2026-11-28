import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environments';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Categoria } from '../models/categoria';

@Injectable({
  providedIn: 'root'
})
export class CategoriaService {

  private readonly url = environment.apiUrl;

  constructor(private http:HttpClient) { }

  lista(): Observable<Categoria[]> {
    return this.http.get<Categoria[]>(`${this.url}categoria/lista`);
  }

  listaActivas(): Observable<Categoria[]> {
    return this.http.get<Categoria[]>(`${this.url}categoria/listaActivas`);
  }

  buscarById(id:number): Observable<Categoria>{
    return this.http.get<Categoria>(`${this.url}categoria/buscarById?Id=${id}`);
  }

  guardar(categ:Categoria): Observable<Categoria> {
    return this.http.post<Categoria>(`${this.url}categoria/guardar`, categ);
  }

  eliminarById(id:number): Observable<string>{
    return this.http.delete<string>(`${this.url}categoria/eliminarById?Id=${id}`);
  }

  actualizar(categoria:Categoria): Observable<Categoria>{
    return this.http.put<Categoria>(`${this.url}categoria/actualizar`,categoria)
  }

  eliminar(id:number):Observable<string>{
    return this.http.delete<string>(`${this.url}categoria/eliminar?Id=${id}`)
  }

}
