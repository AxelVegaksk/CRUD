package maxicassas.ACRUD.services;

import java.util.List;
import maxicassas.ACRUD.entities.Usuarios;

public interface UsuariosServices {

    Usuarios save(Usuarios usuarios);

    List<Usuarios> findAll();

    Usuarios findById(Integer id);

    void deleteById(Integer id);

    Usuarios update(Usuarios usuarios);
}
