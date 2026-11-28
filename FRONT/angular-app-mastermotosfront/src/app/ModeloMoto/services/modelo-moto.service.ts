import { Injectable } from '@angular/core';
import { ModeloMoto } from '../models/modelo-moto';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environments';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class ModeloMotoService {

 private readonly url = environment.apiUrl;
   
     constructor(private http:HttpClient) { }
   
     lista(): Observable<ModeloMoto[]> {
       return this.http.get<ModeloMoto[]>(`${this.url}modeloMoto/lista`);
     }
 
     listaActivas(): Observable<ModeloMoto[]> {
       return this.http.get<ModeloMoto[]>(`${this.url}modeloMoto/listaActivas`);
     }

     buscarPorMarcaMoto(idmarcamoto: number): Observable<ModeloMoto[]> {
       return this.http.get<ModeloMoto[]>(`${this.url}modeloMoto/buscarPorMarcaMoto?idmarcamoto=${idmarcamoto}`);
     }
   
     buscarById(id:number): Observable<ModeloMoto>{
       return this.http.get<ModeloMoto>(`${this.url}modeloMoto/buscarById?Id=${id}`);
     }
   
     guardar(modeloMo:ModeloMoto): Observable<string> {
       return this.http.post<string>(`${this.url}modeloMoto/guardar`, modeloMo);
     }
   
     eliminarById(id:number): Observable<string>{
       return this.http.delete<string>(`${this.url}modeloMoto/eliminarById?Id=${id}`);
     }
   
     actualizar(modeloMo:ModeloMoto){
       return this.http.put<ModeloMoto>(`${this.url}modeloMoto/actualizar`,modeloMo)
     }
 
     eliminar(id:number){
       return this.http.delete<string>(`${this.url}modeloMoto/eliminar?Id=${id}`)
     }
}
