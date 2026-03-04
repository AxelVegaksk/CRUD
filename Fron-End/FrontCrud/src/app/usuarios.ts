

// DECLARACION DE VARIABLES CONECTADAS A BACK


export class Usuarios {
    constructor(public id : number,
        public primerNombre : string,
        public segundoNombre : string,
        public primerApellido : string,
        public segundoApellido : String,
        public cedula : string,
        public tipoDeDocumento : string,
        public genero : string,
        public empresa :string,
        public correo : string,
        public telefono : string,
        public perfil : string){}

}
