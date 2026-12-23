import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { Subject } from 'rxjs';
import { debounceTime, distinctUntilChanged } from 'rxjs/operators';
import { Organisasi } from '../../../services/organisasi.service';
import { OrganisasiAdminService, Ringkasan } from '../../../services/organisasi-admin.service';
import { StatCardComponent } from '../shared/stat-card/stat-card.component';

@Component({
  selector: 'app-ukm',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule, StatCardComponent],
  templateUrl: './ukm.component.html',
  styleUrls: ['./ukm.component.css'],
})
export class UkmComponent implements OnInit {
  loading = false;
  data: Organisasi[] = [];
  ringkasan: Ringkasan = { total: 0, ditampilkan: 0, draf: 0 };

  searchKeyword = '';
  selectedKategori = '';

  showDeleteModal = false;
  deleteTarget: Organisasi | null = null;
  deleting = false;

  toastShow = false;
  toastType: 'success' | 'error' = 'success';
  toastMessage = '';

  private search$ = new Subject<string>();
  private toastTimer: any;

  constructor(
    private adminService: OrganisasiAdminService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.search$.pipe(debounceTime(400), distinctUntilChanged()).subscribe(() => {
      this.load();
    });
    this.load();
  }

  load(): void {
    this.loading = true;
    this.adminService.list(this.searchKeyword || null, this.selectedKategori || null).subscribe({
      next: (data) => {
        this.data = data;
        this.loading = false;
      },
      error: () => {
        this.data = [];
        this.loading = false;
        this.showToast('error', 'Gagal memuat data organisasi.');
      },
    });
    this.adminService.ringkasan().subscribe({
      next: (r) => {
        this.ringkasan = r;
      },
      error: () => {},
    });
  }

  onSearchChange(): void {
    this.search$.next(this.searchKeyword);
  }

  onKategoriChange(): void {
    this.load();
  }

  resetFilters(): void {
    this.searchKeyword = '';
    this.selectedKategori = '';
    this.load();
  }

  openAdd(): void {
    this.router.navigate(['/admin/ukm/tambah']);
  }

  openEdit(item: Organisasi): void {
    this.router.navigate(['/admin/ukm', item.id, 'ubah']);
  }

  openDelete(item: Organisasi): void {
    this.deleteTarget = item;
    this.showDeleteModal = true;
  }

  closeDelete(): void {
    this.showDeleteModal = false;
    this.deleteTarget = null;
  }

  confirmDelete(): void {
    if (!this.deleteTarget || this.deleting) return;
    this.deleting = true;
    this.adminService.remove(this.deleteTarget.id).subscribe({
      next: () => {
        this.deleting = false;
        this.closeDelete();
        this.load();
        this.showToast('success', 'Organisasi berhasil dihapus.');
      },
      error: () => {
        this.deleting = false;
        this.showToast('error', 'Gagal menghapus organisasi.');
      },
    });
  }

  showToast(type: 'success' | 'error', message: string): void {
    this.toastType = type;
    this.toastMessage = message;
    this.toastShow = true;
    clearTimeout(this.toastTimer);
    this.toastTimer = setTimeout(() => (this.toastShow = false), 3500);
  }

  getImageUrl(path: string | null | undefined): string {
    return this.adminService.imageUrl(path);
  }

  kategoriLabel(k: string): string {
    if (k === 'EKSEKUTIF') return 'Eksekutif';
    if (k === 'HIMPUNAN') return 'Himpunan';
    if (k === 'UKM') return 'UKM';
    return k;
  }
}
