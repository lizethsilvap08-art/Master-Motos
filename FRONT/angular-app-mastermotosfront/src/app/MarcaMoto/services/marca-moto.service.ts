import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environments';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MarcaMoto } from '../models/marca-moto';

@Injectable({
  providedIn: 'root'
})
export class MarcaMotoService {

   private readonly url = environment.apiUrl;
    
      constructor(private http:HttpClient) { }
    
      lista(): Observable<MarcaMoto[]> {
        return this.http.get<MarcaMoto[]>(`${this.url}marcaMoto/lista`);
      }

      listaActivas(): Observable<MarcaMoto[]> {
        return this.http.get<MarcaMoto[]>(`${this.url}marcaMoto/listaActivas`);
      }
    
      buscarById(id:number): Observable<MarcaMoto>{
        return this.http.get<MarcaMoto>(`${this.url}marcaMoto/buscarById?Id=${id}`);
      }
    
      guardar(marcaMo:MarcaMoto): Observable<MarcaMoto> {
        return this.http.post<MarcaMoto>(`${this.url}marcaMoto/guardar`, marcaMo);
      }
    
      eliminarById(id:number): Observable<string>{
        return this.http.delete<string>(`${this.url}marcaMoto/eliminarById?Id=${id}`);
      }
    
      actualizar(marcaMo:MarcaMoto){
        return this.http.put<MarcaMoto>(`${this.url}marcaMoto/actualizar`,marcaMo)
      }

      eliminar(id:number){
        return this.http.delete<string>(`${this.url}marcaMoto/eliminar?Id=${id}`)
      }
}
