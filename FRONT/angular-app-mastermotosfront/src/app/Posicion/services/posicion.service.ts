import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environments';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Posicion } from '../models/posicion';

@Injectable({
  providedIn: 'root'
})
export class PosicionService {

  private readonly url = environment.apiUrl;
      
        constructor(private http:HttpClient) { }
      
        lista(): Observable<Posicion[]> {
          return this.http.get<Posicion[]>(`${this.url}posicion/lista`);
        }
      
        buscarById(id:number): Observable<Posicion>{
          return this.http.get<Posicion>(`${this.url}posicion/buscarById?Id=${id}`);
        }
      
        guardar(posicion:Posicion): Observable<string> {
          return this.http.post<string>(`${this.url}posicion/guardar`, posicion);
        }
      
        eliminarById(id:number): Observable<string>{
          return this.http.delete<string>(`${this.url}posicion/eliminarById?Id=${id}`);
        }
      
        actualizar(posicion:Posicion){
          return this.http.put<Posicion>(`${this.url}posicion/actualizar`,posicion)
        }

}
