import { Processo } from "./processo";

export interface Tarefa {
  id?: number;
  titulo?: string;
  dataCriacao?: string;
  prazoConclusao?: string;
  status?: string;
  processo?: Processo;
}
