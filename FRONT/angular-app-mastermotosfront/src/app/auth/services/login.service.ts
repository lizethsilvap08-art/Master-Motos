import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Usuario } from '../../usuarios/models/usuario';
import { environment } from '../../../environments/environments';

@Injectable({
  providedIn: 'root'
})


export class LoginService {

  private readonly  url = environment.apiUrl;

  constructor(private http:HttpClient) {}

  login(usuario:Usuario):Observable<Usuario>{
    return this.http.post<Usuario>( `${this.url}login`,usuario);
  }

}
