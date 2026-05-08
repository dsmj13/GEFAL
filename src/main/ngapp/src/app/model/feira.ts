import { Setor } from "./Setor";

export interface Feira {
    id?: Number;
    nome?: String;
    dataEvento?: String;
    cep: String;
    estado: String;
    cidade: String;
    endereco: String;
    complemento: String;
    numero: Number;
    feiraPermanente: Boolean;
    setores?: Setor[];
}
