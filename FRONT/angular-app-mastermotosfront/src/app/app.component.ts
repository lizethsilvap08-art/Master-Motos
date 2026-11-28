import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { NavigationEnd, Router, RouterOutlet } from '@angular/router';
import { MenuComponent } from './menu/components/menu.component';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, CommonModule, MenuComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {

  mostrarLayout = true;
  menuAbierto: boolean = false;

  constructor(private router: Router) {
    this.router.events.subscribe(event => {
      if (event instanceof NavigationEnd) {
        // Oculta el layout si estás en /login (puedes agregar más rutas aquí)
        this.mostrarLayout = !['/login'].includes(event.urlAfterRedirects);
      }
    });
  }

  title = 'angular-app-mastermotosfront';
}
