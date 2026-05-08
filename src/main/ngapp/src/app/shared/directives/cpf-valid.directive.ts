import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';

export class DocumentoValidator {
  static validate(): ValidatorFn {
    return (control: AbstractControl): ValidationErrors | null => {
      const valor = control.value;
      if (!valor) return null;

      const limpo = String(valor).replace(/\D/g, '');

      // 1. Identifica se é CPF ou CNPJ pelo tamanho
      if (limpo.length === 11) {
        return this.validarCPF(limpo) ? null : { documentoInvalido: true };
      } else if (limpo.length === 14) {
        return this.validarCNPJ(limpo) ? null : { documentoInvalido: true };
      }

      // Se não tiver nem 11 nem 14 dígitos, é inválido
      return { documentoInvalido: true };
    };
  }

  private static validarCPF(cpf: string): boolean {
    if (!!cpf.match(/(\d)\1{10}/)) return false;
    let soma = 0, resto;
    for (let i = 1; i <= 9; i++) soma += parseInt(cpf.substring(i - 1, i)) * (11 - i);
    resto = (soma * 10) % 11;
    if (resto === 10 || resto === 11) resto = 0;
    if (resto !== parseInt(cpf.substring(9, 10))) return false;
    soma = 0;
    for (let i = 1; i <= 10; i++) soma += parseInt(cpf.substring(i - 1, i)) * (12 - i);
    resto = (soma * 10) % 11;
    if (resto === 10 || resto === 11) resto = 0;
    return resto === parseInt(cpf.substring(10, 11));
  }

  private static validarCNPJ(cnpj: string): boolean {
    if (!!cnpj.match(/(\d)\1{13}/)) return false;

    const validarDigito = (s: string, pesos: number[]) => {
      let soma = 0;
      for (let i = 0; i < pesos.length; i++) {
        soma += parseInt(s[i]) * pesos[i];
      }
      let resto = soma % 11;
      return resto < 2 ? 0 : 11 - resto;
    };

    // Pesos para o primeiro dígito: 5,4,3,2,9,8,7,6,5,4,3,2
    const peso1 = [5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2];
    // Pesos para o segundo dígito: 6,5,4,3,2,9,8,7,6,5,4,3,2
    const peso2 = [6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2];

    const digito1 = validarDigito(cnpj.substring(0, 12), peso1);
    const digito2 = validarDigito(cnpj.substring(0, 13), peso2);

    return digito1 === parseInt(cnpj[12]) && digito2 === parseInt(cnpj[13]);
  }
}
