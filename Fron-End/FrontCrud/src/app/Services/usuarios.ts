import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Usuarios } from '../usuarios';

@Injectable({
  providedIn: 'root',
})
export class UsuariosService {

  private apiBase: string = 'http://localhost:8080';

  constructor(private http: HttpClient) {}

  // ✅ LISTAR
  getUsuariosList(): Observable<Usuarios[]> {
    return this.http.get<Usuarios[]>(`${this.apiBase}/call`);
  }

  // ✅ ELIMINAR
  deleteUsuario(id: number): Observable<any> {
    return this.http.delete(`${this.apiBase}/${id}`);
  }

    // ✅ GuaRDAR
createUsuario(usuario: Usuarios) {
  return this.http.post(`${this.apiBase}/create`, usuario);
}

  // ✅ EDITAR
 updateUsuario(usuario: Usuarios) {
  return this.http.put(`${this.apiBase}/update`, usuario);
}

}

