import { Alocacao } from "./alocacao";
import { Usuario } from "./usuario";

export interface Pessoa {
  id?: Number
  nome?: String;
  cpfCnpj?: String;
  dataNascimento?: String;
  telefone?: Number;
  alocacao?: Alocacao;
}
