package maxicassas.ACRUD.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import maxicassas.ACRUD.entities.Usuarios;
import maxicassas.ACRUD.services.UsuariosServices;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


//------ service----//


@RestController
@RequestMapping()
public class UsuariosController {

    private final UsuariosServices usuariosServices;

    
    public UsuariosController(UsuariosServices usuariosServices){
        this.usuariosServices = usuariosServices;
    }



//-----http://localhost:8080/create----//
    @PostMapping("/create")
    public Usuarios save(@RequestBody Usuarios usuarios){
        return usuariosServices.save(usuarios);

    }



//-------http://localhost:8080/call-------//
    @GetMapping("/call")
    public List<Usuarios>findAll(){
        return usuariosServices.findAll();

    }



//-------http://localhost:8080/1-2-3-4-5-6---///////
    @GetMapping("/{id}")
    public Usuarios findById(@PathVariable Integer id){
        return usuariosServices.findById(id);

    }


//-----------http://localhost:8080/-1-2-3-4-5-6-/////
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id){
        usuariosServices.deleteById(id);
    }    


//-------http://localhost:8080//update-----////
    @PutMapping("/update")
    public Usuarios updateUsuarios (@RequestBody Usuarios usuarios){
        Usuarios usuariosINF = usuariosServices.findById(usuarios.getId());

        usuariosINF.setPrimerNombre(usuarios.getPrimerNombre());
        usuariosINF.setSegundoNombre(usuarios.getSegundoNombre());
        usuariosINF.setPrimerApellido(usuarios.getPrimerApellido());
        usuariosINF.setSegundoApellido(usuarios.getSegundoApellido());
        usuariosINF.setCedula(usuarios.getCedula());
        usuariosINF.setTipoDeDocumento(usuarios.getTipoDeDocumento());
        usuariosINF.setGenero(usuarios.getGenero());
        usuariosINF.setEmpresa(usuarios.getEmpresa());
        usuariosINF.setCorreo(usuarios.getCorreo());
        usuariosINF.setTelefono(usuarios.getTelefono());
        usuariosINF.setPerfil(usuarios.getPerfil());
        return usuariosServices.update(usuariosINF);
    }
    
    
    
    


}
