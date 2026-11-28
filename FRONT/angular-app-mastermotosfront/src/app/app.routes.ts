import { Routes } from '@angular/router';
import { LoginComponent } from './auth/components/login.component';
import { ProductoComponent } from './Producto/components/producto/producto.component';
import { loginGuard } from './guards/login.guard';
import { MenuComponent } from './menu/components/menu.component';
import { CategoriaComponent } from './categoria/components/categoria/categoria.component';
import { ProveedorComponent } from './proveedor/components/proveedor/proveedor.component';
import { MarcaMotoComponent } from './MarcaMoto/components/marca-moto/marca-moto.component';
import { MarcaRepuestoComponent } from './MarcaRepuesto/components/marca-repuesto/marca-repuesto.component';
import { ModeloMotoComponent } from './ModeloMoto/components/modelo-moto/modelo-moto.component';
import { ColorComponent } from './Color/components/color/color.component';
import { PosicionComponent } from './Posicion/components/posicion/posicion.component';
import { TipoProductoComponent } from './TipoProducto/components/tipo-producto/tipo-producto.component';

export const routes: Routes = [
    {
        path: '',
        redirectTo: '/login',
        pathMatch: 'full'
    },
    {
        path: 'login',
        component:LoginComponent
    },
    {
        path:'producto',
        component:ProductoComponent,
        canActivate:[loginGuard]
    },
    {
        path:'menu',
        component:MenuComponent,
        canActivate:[loginGuard]
    },
    {
        path:'categoria',
        component:CategoriaComponent,
        canActivate:[loginGuard]
    },

    {
        path:'proveedor',
        component:ProveedorComponent,
        canActivate:[loginGuard]
    },

    {
        path:'marcaMoto',
        component:MarcaMotoComponent,
        canActivate:[loginGuard]
    },

    {
        path:'marcaRepuesto',
        component:MarcaRepuestoComponent,
        canActivate:[loginGuard]
    },

    {
        path:'modeloMoto',
        component:ModeloMotoComponent,
        canActivate:[loginGuard]
    },

    {
        path:'color',
        component:ColorComponent,
        canActivate:[loginGuard]
    },

    {
        path:'posicion',
        component:PosicionComponent,
        canActivate:[loginGuard]
    },

    {
        path:'tipoProducto',
        component:TipoProductoComponent,
        canActivate:[loginGuard]
    }
];
