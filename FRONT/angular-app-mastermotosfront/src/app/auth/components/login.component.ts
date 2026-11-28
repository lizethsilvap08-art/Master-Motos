import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Usuario } from '../../usuarios/models/usuario';
import Swal from 'sweetalert2';
import { LoginService } from '../services/login.service';
import { jwtDecode } from 'jwt-decode';
import { AuthService } from '../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  usario:Usuario;
  mostrarPassword: boolean = false;

  constructor(private service:LoginService,private auth: AuthService,private router: Router) {
    this.usario = new Usuario();
  }

  onSubmit() {
    if(!this.usario.nombreusuario || !this.usario.password) {
      Swal.fire(
        'Error',
        'Por favor, complete todos los campos',
        'error'
      )
    }else {
      console.log(this.usario);
      this.service.login(this.usario).subscribe({
        next: (response:any) =>{
          const token = response.token;
          const nombreusuario = response.nombreusuario;
          const mensaje = response.mensaje;
          console.log(token);
          const payload: any = jwtDecode(token);
          console.log('Payload:', payload);
          this.auth.setToken(token);
          this.router.navigate(['/producto']);
          //const payload: TokenPayload = jwtDecode(token);
        },
        error: (error) => {
          console.error('Error al iniciar sesión', error);
          Swal.fire(
            'Error',
            error.error.mensaje,
            'error'
          )
        },
      });
    }
    
  }

}
