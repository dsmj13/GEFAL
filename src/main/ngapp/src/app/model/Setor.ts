import { Feira } from "./feira";
import { Lote } from "./lote";

export interface Setor {
    id?: Number;
    nome?: String;
    corIdentificacao?: String;
    feira?: Feira
    lotes?: Lote[]
}
