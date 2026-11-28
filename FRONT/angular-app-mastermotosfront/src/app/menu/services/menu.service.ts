import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Modulo } from '../models/menu';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environments';
import { map } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class MenuService {

  constructor(private http:HttpClient) { }

  private readonly  url = environment.apiUrl;

  getMenu(): Observable<Modulo[]> {
    return this.http.get<Modulo[]>(`${this.url}menu/obtenerMenuPorUsuario`).pipe(
    map(modulos =>
      modulos
        .sort((a, b) => a.idmodulo - b.idmodulo)
        .map(modulo => ({
          ...modulo,
          submodulos: [...modulo.submodulos]
            .sort((a, b) => a.idsubmodulo - b.idsubmodulo)
        }))
    )
  );
  }
  

}
