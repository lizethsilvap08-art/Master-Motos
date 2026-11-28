import { Component } from '@angular/core';
import { Modulo } from '../models/menu';
import { RouterModule, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { MenuService } from '../services/menu.service';
import { Input, Output, EventEmitter } from '@angular/core';
import { AuthService } from '../../auth/services/auth.service';


@Component({
  selector: 'app-menu',
  imports: [RouterModule,CommonModule],
  templateUrl: './menu.component.html',
  styleUrl: './menu.component.css'
})
export class MenuComponent {

  constructor(private menuService: MenuService,
  private auth: AuthService,
  private router: Router) {}

  @Input() abierto: boolean = true;

@Output() cerrar = new EventEmitter<void>();

  ngOnInit(): void {
    // Aquí se llama el servicio
    this.menuService.getMenu().subscribe({
      next: (data) => {
        this.menu = data;
      },
      error: (err) => {
        console.error('Error al obtener el menú:', err);
      }
    });
  }

  menu: Modulo[] = [];

toggle(modulo: Modulo) {
  modulo.expandido = !modulo.expandido;
}

cerrarSesion(): void {
  this.auth.logout();
  this.router.navigate(['/login']);
}

}
