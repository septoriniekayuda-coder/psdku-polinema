import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { HeroSectionComponent } from '../../../shared/components/hero-section/hero-section.component';
import { OrganisasiService, Organisasi } from '../../../services/organisasi.service';

interface FilterItem {
  label: string;
  value: string | null;
}

@Component({
  selector: 'app-ukm-page',
  standalone: true,
  imports: [CommonModule, RouterModule, HeroSectionComponent],
  templateUrl: './ukm-page.component.html',
  styleUrls: ['./ukm-page.component.css'],
})
export class UkmPageComponent implements OnInit {
  organisasiList: Organisasi[] = [];
  filteredList: Organisasi[] = [];
  loading = true;
  error = '';
  total = 0;

  selectedFilter = 'semua';
  filters: FilterItem[] = [
    { label: 'Semua', value: null },
    { label: 'Eksekutif', value: 'EKSEKUTIF' },
    { label: 'Himpunan', value: 'HIMPUNAN' },
    { label: 'UKM', value: 'UKM' },
  ];

  constructor(private orgService: OrganisasiService) {}

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.error = '';
    const kategori = this.selectedFilter === 'semua' ? null : this.selectedFilter;
    this.orgService.list(kategori).subscribe({
      next: (data) => {
        this.organisasiList = data;
        this.filteredList = data;
        this.total = data.length;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Gagal memuat data organisasi. Coba lagi nanti.';
        this.loading = false;
      },
    });
  }

  onFilterChange(value: string | null): void {
    this.selectedFilter = value === null ? 'semua' : value;
    this.loading = true;
    this.orgService.list(this.selectedFilter === 'semua' ? null : this.selectedFilter).subscribe({
      next: (data) => {
        this.filteredList = data;
        this.total = data.length;
        this.loading = false;
      },
      error: () => {
        this.filteredList = [];
        this.total = 0;
        this.loading = false;
      },
    });
  }

  isActive(value: string | null): boolean {
    return this.selectedFilter === (value === null ? 'semua' : value);
  }

  categoryLabel(kategori: string | null | undefined): string {
    switch (kategori) {
      case 'EKSEKUTIF':
        return 'Eksekutif';
      case 'HIMPUNAN':
        return 'Himpunan';
      case 'UKM':
        return 'UKM';
      default:
        return kategori || 'Lainnya';
    }
  }

  categoryClass(kategori: string | null | undefined): string {
    switch (kategori) {
      case 'EKSEKUTIF':
        return 'bg-orange-50 text-orange-700 border-orange-200';
      case 'HIMPUNAN':
        return 'bg-blue-50 text-blue-700 border-blue-200';
      case 'UKM':
        return 'bg-emerald-50 text-emerald-700 border-emerald-200';
      default:
        return 'bg-slate-50 text-slate-600 border-slate-200';
    }
  }

  getImageUrl(path: string | null | undefined, kode?: string | null): string {
    return this.orgService.imageUrl(path, kode);
  }
}
