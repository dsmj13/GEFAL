import { Pessoa } from "./pessoa";

export interface Usuario {
    id?: Number;
    email?: String;
    password?: String;
    authorities?: String;
    tipoUsuario?: Number;
    pessoa?: Pessoa;
    statusUsuario?: Number;
}
