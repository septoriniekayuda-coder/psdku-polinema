import { CommonModule } from '@angular/common';
import { Component, Input, OnChanges, OnDestroy, OnInit, SimpleChanges } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Informasi, InformasiRequest } from '../../../../models/informasi.model';
import { InformasiService } from '../../../../services/informasi.service';

@Component({
  selector: 'app-admin-informasi-crud',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './informasi-crud.component.html',
})
export class InformasiCrudComponent implements OnInit, OnChanges, OnDestroy {
  @Input() jenis: 'BERITA' | 'PENGUMUMAN' = 'BERITA';

  data: Informasi[] = [];
  loading = false;
  searchTerm = '';
  categoryTerm = '';
  statusTerm = '';
  errorMessage = '';
  successMessage = '';

  showModal = false;
  editing: Informasi | null = null;
  saving = false;
  formError = '';
  selectedFileName = '';
  imagePreview = '';
  private selectedFile?: File;
  private searchTimer: ReturnType<typeof setTimeout> | null = null;
  private toastTimer: ReturnType<typeof setTimeout> | null = null;

  form: InformasiRequest = this.emptyForm();

  constructor(private informasiService: InformasiService) {}

  ngOnInit(): void {
    this.load();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['jenis'] && !changes['jenis'].firstChange) {
      this.searchTerm = '';
      this.categoryTerm = '';
      this.statusTerm = '';
      this.load();
    }
  }

  ngOnDestroy(): void {
    if (this.searchTimer) clearTimeout(this.searchTimer);
    if (this.toastTimer) clearTimeout(this.toastTimer);
  }

  get pageTitle(): string {
    return this.jenis === 'BERITA' ? 'Berita' : 'Pengumuman';
  }

  get pageSubtitle(): string {
    return this.jenis === 'BERITA'
      ? 'Kelola semua berita kampus, termasuk informasi beasiswa.'
      : 'Kelola semua pengumuman resmi kampus.';
  }

  load(): void {
    this.loading = true;
    this.errorMessage = '';
    this.informasiService
      .adminList({
        q: this.searchTerm.trim() || undefined,
        kategori: this.categoryTerm || undefined,
        status: this.statusTerm || undefined,
        jenis: this.jenis,
      })
      .subscribe({
        next: (res) => {
          this.data = res;
          this.loading = false;
        },
        error: (err) => {
          this.data = [];
          this.loading = false;
          this.errorMessage = err?.error?.message ?? 'Gagal memuat data.';
        },
      });
  }

  onSearchInput(): void {
    if (this.searchTimer) clearTimeout(this.searchTimer);
    this.searchTimer = setTimeout(() => this.load(), 300);
  }

  resetFilter(): void {
    this.searchTerm = '';
    this.categoryTerm = '';
    this.statusTerm = '';
    this.load();
  }

  openAdd(): void {
    this.editing = null;
    this.form = this.emptyForm();
    this.selectedFile = undefined;
    this.selectedFileName = '';
    this.imagePreview = '';
    this.formError = '';
    this.showModal = true;
  }

  openEdit(item: Informasi): void {
    this.editing = item;
    this.form = {
      jenis: item.jenis,
      judul: item.judul,
      slug: item.slug,
      kategori: item.kategori,
      ringkasan: item.ringkasan ?? '',
      konten: item.konten ?? '',
      tanggal: item.tanggal,
      gambar: item.gambar ?? '',
      batasPendaftaran: item.batasPendaftaran ?? '',
      penyelenggara: item.penyelenggara ?? '',
      status: item.status,
    };
    this.selectedFile = undefined;
    this.selectedFileName = '';
    this.imagePreview = this.imageUrl(item.gambar);
    this.formError = '';
    this.showModal = true;
  }

  closeModal(): void {
    if (this.saving) return;
    this.showModal = false;
    this.editing = null;
  }

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];
    if (!file) return;
    if (file.type !== 'image/png' && file.type !== 'image/jpeg') {
      this.formError = 'Hanya file PNG atau JPG yang diperbolehkan.';
      input.value = '';
      return;
    }
    if (file.size > 5 * 1024 * 1024) {
      this.formError = 'Ukuran gambar maksimal 5MB.';
      input.value = '';
      return;
    }
    this.formError = '';
    this.selectedFile = file;
    this.selectedFileName = file.name;
    this.imagePreview = URL.createObjectURL(file);
  }

  submit(): void {
    this.formError = '';
    if (!this.form.judul?.trim()) {
      this.formError = 'Judul wajib diisi.';
      return;
    }
    if (!this.form.kategori) {
      this.formError = 'Kategori wajib dipilih.';
      return;
    }
    if (!this.form.konten?.trim()) {
      this.formError = 'Konten wajib diisi.';
      return;
    }
    if (!this.form.tanggal) {
      this.formError = 'Tanggal wajib diisi.';
      return;
    }
    if (this.form.kategori === 'BEASISWA' && !this.form.batasPendaftaran) {
      this.formError = 'Batas pendaftaran wajib diisi untuk kategori Beasiswa.';
      return;
    }

    this.saving = true;
    if (this.selectedFile) {
      this.informasiService.upload(this.selectedFile).subscribe({
        next: (res) => {
          this.form.gambar = res.url;
          this.persist();
        },
        error: (err) => {
          this.saving = false;
          this.formError = err?.error?.message ?? 'Gagal mengunggah gambar.';
        },
      });
    } else {
      this.persist();
    }
  }

  private persist(): void {
    const body = this.buildPayload();
    const request$ = this.editing
      ? this.informasiService.update(this.editing.id, body)
      : this.informasiService.create(body);

    request$.subscribe({
      next: () => {
        this.saving = false;
        this.showModal = false;
        this.editing = null;
        this.showSuccess(this.jenis === 'BERITA' ? 'Berita berhasil disimpan.' : 'Pengumuman berhasil disimpan.');
        this.load();
      },
      error: (err) => {
        this.saving = false;
        this.formError = err?.error?.message ?? 'Gagal menyimpan data.';
      },
    });
  }

  private buildPayload(): InformasiRequest {
    return {
      jenis: this.jenis,
      judul: this.form.judul.trim(),
      slug: this.form.slug?.trim() || undefined,
      kategori: this.form.kategori,
      ringkasan: this.form.ringkasan?.trim() || '',
      konten: this.form.konten,
      tanggal: this.form.tanggal,
      gambar: this.form.gambar || '',
      batasPendaftaran:
        this.form.kategori === 'BEASISWA' && this.form.batasPendaftaran ? this.form.batasPendaftaran : null,
      penyelenggara: this.form.penyelenggara?.trim() || null,
      status: this.form.status || 'TAMPIL',
    };
  }

  delete(item: Informasi): void {
    if (typeof window !== 'undefined' && !window.confirm(`Hapus "${item.judul}"? Tindakan ini tidak dapat dibatalkan.`)) {
      return;
    }
    this.informasiService.delete(item.id).subscribe({
      next: () => {
        this.showSuccess('Data berhasil dihapus.');
        this.load();
      },
      error: (err) => {
        this.errorMessage = err?.error?.message ?? 'Gagal menghapus data.';
      },
    });
  }

  categoryLabel(kategori: string): string {
    const map: Record<string, string> = {
      AKADEMIK: 'Akademik',
      KEMAHASISWAAN: 'Kemahasiswaan',
      BEASISWA: 'Beasiswa',
      UMUM: 'Umum',
    };
    return map[kategori] ?? kategori;
  }

  categoryClass(kategori: string): string {
    const map: Record<string, string> = {
      AKADEMIK: 'bg-blue-100 text-blue-700',
      KEMAHASISWAAN: 'bg-purple-100 text-purple-700',
      BEASISWA: 'bg-emerald-100 text-emerald-700',
      UMUM: 'bg-slate-100 text-slate-700',
    };
    return map[kategori] ?? map['UMUM'];
  }

  imageUrl(path?: string | null): string {
    const value = path?.trim();
    if (!value) return '';
    if (value.startsWith('http://') || value.startsWith('https://') || value.startsWith('/')) return value;
    if (value.startsWith('assets/')) return '/' + value;
    return `/uploads/${value}`;
  }

  formatDate(dateStr?: string | null): string {
    if (!dateStr) return '-';
    const date = new Date(dateStr + (dateStr.length === 10 ? 'T00:00:00' : ''));
    if (isNaN(date.getTime())) return dateStr;
    return date.toLocaleDateString('id-ID', { day: 'numeric', month: 'short', year: 'numeric' });
  }

  private emptyForm(): InformasiRequest {
    return {
      jenis: this.jenis,
      judul: '',
      slug: '',
      kategori: 'UMUM',
      ringkasan: '',
      konten: '',
      tanggal: this.todayISO(),
      gambar: '',
      batasPendaftaran: '',
      penyelenggara: '',
      status: 'TAMPIL',
    };
  }

  private todayISO(): string {
    const d = new Date();
    const m = String(d.getMonth() + 1).padStart(2, '0');
    const day = String(d.getDate()).padStart(2, '0');
    return `${d.getFullYear()}-${m}-${day}`;
  }

  private showSuccess(message: string): void {
    this.successMessage = message;
    if (this.toastTimer) clearTimeout(this.toastTimer);
    this.toastTimer = setTimeout(() => (this.successMessage = ''), 3500);
  }
}
