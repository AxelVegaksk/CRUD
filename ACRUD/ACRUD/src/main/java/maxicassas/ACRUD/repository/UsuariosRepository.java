package maxicassas.ACRUD.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import maxicassas.ACRUD.entities.Usuarios;

@Repository

public interface UsuariosRepository extends JpaRepository < Usuarios , Integer > {

    
}

//------ REPOCITORY-----//   