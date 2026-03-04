import { Routes } from '@angular/router';
import { UsuariosList } from './components/usuarios/usuarios';

export const routes: Routes = [
    { path: '', redirectTo: '/usuarios', pathMatch: 'full' },
    { path: 'usuarios', component: UsuariosList }
];
