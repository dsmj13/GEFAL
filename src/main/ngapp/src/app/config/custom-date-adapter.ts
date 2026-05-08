import { formatDate } from "@angular/common";
import { NativeDateAdapter } from "@angular/material/core";

export class CustomDateAdapter extends NativeDateAdapter {
  override format(date: Date, displayFormat: any): string {
    const days = date.getDate();
    const months = date.getMonth() + 1;
    const year = date.getFullYear();
    return formatDate(new Date(days, months, year), 'dd/MM/yyyy', 'pt-BR')
  }
}
