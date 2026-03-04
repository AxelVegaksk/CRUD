package maxicassas.ACRUD.services;

import java.util.List;

import org.springframework.stereotype.Service;

import maxicassas.ACRUD.entities.Usuarios;
import maxicassas.ACRUD.expcions.ResourceNotFound;
import maxicassas.ACRUD.repository.UsuariosRepository;

@Service
public class UsuariosServiceImpl implements UsuariosServices {

    private final UsuariosRepository usuariosRepository;

    public UsuariosServiceImpl(UsuariosRepository usuariosRepository){
        this.usuariosRepository = usuariosRepository;
    }

    // --- SAVE USER ---
    @Override
    public Usuarios save(Usuarios usuarios) {
        return usuariosRepository.save(usuarios);
    }

    // --- LIST ALL ---
    @Override
    public List<Usuarios> findAll() {
        return usuariosRepository.findAll();
    }

    // --- FIND BY ID ---
    @Override
    public Usuarios findById(Integer id) {
        return usuariosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound());
    }

    // --- DELETE BY ID ---
    @Override
    public void deleteById(Integer id) {
        usuariosRepository.deleteById(id);
    }

    // --- UPDATE ---
    @Override
    public Usuarios update(Usuarios usuarios) {
        return usuariosRepository.save(usuarios);
    }
}
