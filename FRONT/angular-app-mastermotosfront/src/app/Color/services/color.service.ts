import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environments';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Color } from '../models/color';

@Injectable({
  providedIn: 'root'
})
export class ColorService {

  private readonly url = environment.apiUrl;
    
      constructor(private http:HttpClient) { }
    
      lista(): Observable<Color[]> {
        return this.http.get<Color[]>(`${this.url}color/lista`);
      }
    
      buscarById(id:number): Observable<Color>{
        return this.http.get<Color>(`${this.url}color/buscarById?Id=${id}`);
      }
    
      guardar(color:Color): Observable<string> {
        return this.http.post<string>(`${this.url}color/guardar`, color);
      }
    
      eliminarById(id:number): Observable<string>{
        return this.http.delete<string>(`${this.url}color/eliminarById?Id=${id}`);
      }
    
      actualizar(color:Color){
        return this.http.put<Color>(`${this.url}color/actualizar`,color)
      }

}
