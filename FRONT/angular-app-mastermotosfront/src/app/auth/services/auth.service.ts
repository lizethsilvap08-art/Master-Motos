import { Injectable } from '@angular/core';
import { jwtDecode } from 'jwt-decode';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private tokenKey = 'token';

  constructor() { }
  
   // Guardar token
   setToken(token: string): void {
    localStorage.setItem(this.tokenKey, token);
  }

  // Obtener token
  getToken(): string | null {
    return localStorage.getItem(this.tokenKey);
  }

  // Eliminar token (logout)
  logout(): void {
    localStorage.removeItem(this.tokenKey);
  }

  // Decodificar token
  getDecodedToken(): any | null {
    const token = this.getToken();
    if (!token) return null;
    try {
      return jwtDecode(token);
    } catch (error) {
      console.error('Token inválido', error);
      return null;
    }
  }

  // Saber si el usuario está autenticado
  isLoggedIn(): boolean {
    const decoded = this.getDecodedToken();
    if (!decoded) return false;

    // Verificamos expiración si viene con campo "exp"
    const exp = decoded.exp;
    if (exp) {
      const now = Math.floor(Date.now() / 1000);
      return exp > now;
    }

    return true;
  }

  // Obtener nombreusuario desde el token
  getUsername(): string | null {
    const decoded = this.getDecodedToken();
    return decoded?.sub || null; // depende de cómo lo devuelve tu backend
  }

  getUserRoles(): string[] {
    const decoded = this.getDecodedToken();
    if (!decoded || !decoded.authorities) return [];
  
    try {
      // Parseamos el string que contiene el array de objetos
      const rolesArray = JSON.parse(decoded.authorities);
      return rolesArray.map((r: any) => r.authority);
    } catch (error) {
      console.error('Error al parsear roles:', error);
      return [];
    }
  }

}
