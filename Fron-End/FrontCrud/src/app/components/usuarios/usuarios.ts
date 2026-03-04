import { Component, OnInit } from '@angular/core';
import { UsuariosService } from '../../Services/usuarios';
import { ButtonModule } from 'primeng/button';
import { FormsModule } from '@angular/forms';
import { FloatLabelModule } from 'primeng/floatlabel';
import { InputTextModule } from 'primeng/inputtext';
import { DialogModule } from 'primeng/dialog';
import { TableModule } from 'primeng/table';
import { Usuarios } from '../../usuarios';
import { CommonModule } from '@angular/common';
import { SelectModule } from 'primeng/select';

@Component({
  selector: 'app-usuarios',
  standalone: true,
  imports: [
    ButtonModule,
    InputTextModule,
    FormsModule,
    FloatLabelModule,
    DialogModule,
    TableModule,
    CommonModule,
    SelectModule
  ],
  templateUrl: './usuarios.html',
  styleUrls: ['./usuarios.css'],
})
export class UsuariosList implements OnInit {

// EDITAR USUARIOS  

editarUsuario(usuario: Usuarios) {
  this.usuarioSeleccionado = { ...usuario }; // copia 
  this.editar = true;
}


eliminarUsuario(usuario: any) {
  this.usuarioSeleccionado = usuario;
  this.eliminar = true;
}
  usuarios: Usuarios[] = [];

  constructor(private usuariosService: UsuariosService) {}

  ngOnInit(): void {
    this.listUsuarios();
  }

  listUsuarios() {
    this.usuariosService.getUsuariosList().subscribe((data) => {
      this.usuarios = data;
      console.log(this.usuarios);
    });
  }

  // CONEXIONES A MODALES
  editar : boolean = false;
  crear: boolean = false;
  eliminar : boolean = false;

  usuarioSeleccionado: Usuarios | null = null;

  showDialog() {
    this.crear = true;
  }

  showEdit() {
    this.editar = true;
  }

showEliminar(usuario: any) {
  this.usuarioSeleccionado = usuario;
  this.eliminar = true;
}

// METODO DE PARA ELIMINAR USUARIOS
deleteUsuario() {
  

  if (!this.usuarioSeleccionado) return;

  this.usuariosService.deleteUsuario(this.usuarioSeleccionado.id)
    .subscribe({
      next: () => {
        this.listUsuarios(); // recargar tabla
        this.eliminar = false; // cerrar modal
      },
      error: (err) => {
        console.error('Error eliminando usuario', err);
      }
    });
}

// METODO PARR GUARDAR USUARIO
guardarUsuario() {

  this.usuariosService.createUsuario(this.nuevoUsuario).subscribe({
    next: () => {
      this.listUsuarios();                // Recarga tabla
      this.crear = false;                 // Cierra modal
      this.nuevoUsuario = {} as Usuarios; // Limpia formulario
    },
    error: (err) => {
      console.error('Error creando usuario', err);
    }
  });
}

// objeto que guarda informacion
  nuevoUsuario: Usuarios = {} as Usuarios;

// METODO PARA REFESCAR
  actualizarUsuario() {

  if (!this.usuarioSeleccionado) return;

  const usuario = this.usuarioSeleccionado;

  this.usuariosService.updateUsuario(usuario)
    .subscribe({
      next: () => {
        this.listUsuarios();
        this.editar = false;
        this.usuarioSeleccionado = null;
      },
      error: (err: any) => {
        console.error('Error actualizando usuario', err);
      }
    });
}

// OBCIONES DE PERFIL
perfiles = [
  { label: 'Usuario', value: 'USER' },
  { label: 'Admin', value: 'ADMIN' },
  { label: 'Super Admin', value: 'SUPERADMIN' }
];

// OBCIONES DE EMPRESAS
empresas = [
  { label: 'Maxicassas', value: 'Maxicassas' },
  { label: 'Pego Max', value:'PegoMax' },
  { label: 'Agro Industrias', value: 'AgroIndustrias' },
  { label: 'Tu Casa', value: 'TuCasa' },
  { label: 'Inovapack', value:' Innovapack'  }
];

// OBCIONES DE TIPO DE DOCUMENTO
TYipoDeDocumento = [
  { label: 'Cedula', value: 'CEDULA' },
  { label: 'Cedula De Extranjeria', value: 'CedulaExtranjera' },
  { label: 'Targeta De Identidad', value: 'Targeta' }
];








}  






