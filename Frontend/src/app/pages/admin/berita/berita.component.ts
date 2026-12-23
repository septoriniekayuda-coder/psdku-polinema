import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { InformasiCrudComponent } from '../shared/informasi-crud/informasi-crud.component';

@Component({
  selector: 'app-berita',
  standalone: true,
  imports: [CommonModule, InformasiCrudComponent],
  template: `<app-admin-informasi-crud [jenis]="'BERITA'"></app-admin-informasi-crud>`,
})
export class BeritaComponent {}
