package maxicassas.ACRUD.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

//------ ENTIDdD USUARIO-----//
@Entity
@Table(name = "usuarios")
public class Usuarios {

    //------VARIABLES-----//
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "primer_nombre", nullable = false)
    private String primerNombre;
    
    @Column(name = "segundo_nombre", nullable = false)
    private String segundoNombre;

    @Column(name = "primer_apellido", nullable = false)
    private String primerApellido;

    @Column(name = "segundo_apellido", nullable = false)
    private String segundoApellido;

    @Column(unique = true, nullable = false)
    private String cedula;

    @Column(name = "tipo_documento", nullable = false)   
    private String tipoDeDocumento;

    @Column(nullable = false)
    private String genero;

    @Column(nullable = false)
    private String empresa;

    @Column(nullable = false, unique = true)
    private String correo;

    @Column(unique = true, nullable = false)
    private String telefono;

    @Column(nullable = false)
    private String perfil;


    public Usuarios() {
    }

//------CONTRUCTOR-----//
    public Usuarios(Integer id, String primerNombre, String segundoNombre,
                     String primerApellido, String segundoApellido,
                     String cedula, String tipoDeDocumento,
                     String genero, String empresa,
                     String correo, String telefono, String perfil) {


        this.id = id;
        this.primerNombre = primerNombre;
        this.segundoNombre = segundoNombre;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.cedula = cedula;
        this.tipoDeDocumento = tipoDeDocumento;
        this.genero = genero;
        this.empresa = empresa;
        this.correo = correo;
        this.telefono = telefono;
        this.perfil = perfil;
        
    }

    //----- GETTERS AND SETTERS----//
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getTipoDeDocumento() {
        return tipoDeDocumento;
    }

    public void setTipoDeDocumento(String tipoDeDocumento) {
        this.tipoDeDocumento = tipoDeDocumento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }
}

