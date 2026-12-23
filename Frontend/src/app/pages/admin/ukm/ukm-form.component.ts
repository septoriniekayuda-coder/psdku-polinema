import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import {
  FormArray,
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { firstValueFrom } from 'rxjs';
import { Organisasi } from '../../../services/organisasi.service';
import { OrganisasiAdminService, OrganisasiPayload } from '../../../services/organisasi-admin.service';

interface ExistingGaleri {
  id: number;
  path: string;
  url: string;
}

@Component({
  selector: 'app-ukm-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './ukm-form.component.html',
  styleUrls: ['./ukm-form.component.css'],
})
export class UkmFormComponent implements OnInit {
  form: FormGroup;
  mode: 'tambah' | 'ubah' = 'tambah';
  organisasiId: number | null = null;

  loadingData = false;
  saving = false;
  submitted = false;
  serverError = '';

  // Logo
  logoFile: File | null = null;
  logoPreview: string | null = null;
  logoError = '';

  // Struktur Organisasi
  strukturFile: File | null = null;
  strukturPreview: string | null = null;
  strukturError = '';

  // Galeri
  existingGaleri: ExistingGaleri[] = [];
  pendingGaleri: { file: File; preview: string }[] = [];
  galeriError = '';
  deletingGaleriId: number | null = null;

  toastShow = false;
  toastType: 'success' | 'error' = 'success';
  toastMessage = '';
  private toastTimer: any;

  constructor(
    private fb: FormBuilder,
    private route: ActivatedRoute,
    private router: Router,
    private adminService: OrganisasiAdminService,
  ) {
    this.form = this.fb.group({
      kode: ['', [Validators.required, Validators.maxLength(100)]],
      nama: ['', [Validators.required, Validators.maxLength(150)]],
      kategori: ['', Validators.required],
      deskripsiSingkat: ['', Validators.maxLength(500)],
      tentang: [''],
      visi: [''],
      misiText: [''],
      periode: ['', Validators.maxLength(100)],
      email: ['', Validators.email],
      instagram: ['', Validators.maxLength(150)],
      lokasiSekretariat: ['', Validators.maxLength(255)],
      penanggungJawab: ['', Validators.maxLength(150)],
      namaProdi: ['', Validators.maxLength(150)],
      contactPerson: ['', Validators.maxLength(150)],
      strukturOrganisasi: [''],
      status: ['DRAF', Validators.required],
      urutanTampil: [1, [Validators.required, Validators.min(0)]],
      pengurus: this.fb.array([]),
      kegiatan: this.fb.array([]),
    });
  }

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.mode = 'ubah';
      this.organisasiId = Number(idParam);
      this.loadData(this.organisasiId);
    } else {
      this.addPengurus();
    }
  }

  // ---------- FormArray helpers ----------
  get pengurusArray(): FormArray {
    return this.form.get('pengurus') as FormArray;
  }

  get kegiatanArray(): FormArray {
    return this.form.get('kegiatan') as FormArray;
  }

  newPengurus(nama = '', jabatan = ''): FormGroup {
    return this.fb.group({
      nama: [nama, Validators.required],
      jabatan: [jabatan, Validators.required],
    });
  }

  newKegiatan(judul = '', tanggal = ''): FormGroup {
    return this.fb.group({
      judul: [judul, Validators.required],
      tanggal: [tanggal, Validators.required],
    });
  }

  addPengurus(): void {
    this.pengurusArray.push(this.newPengurus());
  }

  removePengurus(index: number): void {
    this.pengurusArray.removeAt(index);
  }

  addKegiatan(): void {
    this.kegiatanArray.push(this.newKegiatan());
  }

  removeKegiatan(index: number): void {
    this.kegiatanArray.removeAt(index);
  }

  // ---------- Load existing ----------
  loadData(id: number): void {
    this.loadingData = true;
    this.adminService.getById(id).subscribe({
      next: (data) => {
        this.patch(data);
        this.loadingData = false;
      },
      error: () => {
        this.loadingData = false;
        this.serverError = 'Gagal memuat data organisasi.';
      },
    });
  }

  patch(data: Organisasi): void {
    this.form.patchValue({
      kode: data.kode,
      nama: data.nama,
      kategori: data.kategori,
      deskripsiSingkat: data.deskripsiSingkat || '',
      tentang: data.tentang || '',
      visi: data.visi || '',
      misiText: (data.misi || []).join('\n'),
      periode: data.periode || '',
      email: data.email || '',
      instagram: data.instagram || '',
      lokasiSekretariat: data.lokasiSekretariat || '',
      penanggungJawab: data.penanggungJawab || '',
      namaProdi: data.namaProdi || '',
      contactPerson: data.contactPerson || '',
      strukturOrganisasi: data.strukturOrganisasi || '',
      status: data.status,
      urutanTampil: data.urutanTampil,
    });
    this.logoPreview = data.logo ? this.adminService.imageUrl(data.logo) : null;
    this.strukturPreview = data.strukturOrganisasi ? this.adminService.imageUrl(data.strukturOrganisasi) : null;

    this.pengurusArray.clear();
    (data.pengurus || []).forEach((p) => this.pengurusArray.push(this.newPengurus(p.nama, p.jabatan)));
    if (this.pengurusArray.length === 0) this.addPengurus();

    this.kegiatanArray.clear();
    (data.kegiatan || []).forEach((k) => this.kegiatanArray.push(this.newKegiatan(k.judul, k.tanggal)));

    this.existingGaleri = (data.fotoGaleri || []).map((g) => ({
      id: g.id,
      path: g.path,
      url: this.adminService.imageUrl(g.path),
    }));
  }

  // ---------- Files ----------
  validateImage(file: File): string {
    const okTypes = ['image/png', 'image/jpeg', 'image/jpg'];
    if (!okTypes.includes(file.type)) return 'Format file harus PNG atau JPG.';
    if (file.size > 5 * 1024 * 1024) return 'Ukuran file maksimal 5MB.';
    return '';
  }

  onLogoSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0] || null;
    this.logoError = '';
    if (!file) return;
    const err = this.validateImage(file);
    if (err) {
      this.logoError = err;
      return;
    }
    this.logoFile = file;
    this.logoPreview = URL.createObjectURL(file);
  }

  onStrukturSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0] || null;
    this.strukturError = '';
    if (!file) return;
    const err = this.validateImage(file);
    if (err) {
      this.strukturError = err;
      return;
    }
    this.strukturFile = file;
    this.strukturPreview = URL.createObjectURL(file);
  }

  onGaleriSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const files = Array.from(input.files || []);
    this.galeriError = '';
    for (const file of files) {
      const err = this.validateImage(file);
      if (err) {
        this.galeriError = err;
        continue;
      }
      this.pendingGaleri.push({ file, preview: URL.createObjectURL(file) });
    }
    input.value = '';
  }

  removePendingGaleri(index: number): void {
    this.pendingGaleri.splice(index, 1);
  }

  deleteExistingGaleri(g: ExistingGaleri): void {
    if (!this.organisasiId) return;
    this.deletingGaleriId = g.id;
    this.adminService.deleteGaleri(this.organisasiId, g.id).subscribe({
      next: () => {
        this.existingGaleri = this.existingGaleri.filter((x) => x.id !== g.id);
        this.deletingGaleriId = null;
        this.showToast('success', 'Foto galeri dihapus.');
      },
      error: () => {
        this.deletingGaleriId = null;
        this.showToast('error', 'Gagal menghapus foto galeri.');
      },
    });
  }

  // ---------- Submit ----------
  buildPayload(): OrganisasiPayload {
    const v = this.form.value;
    return {
      kode: (v.kode || '').trim(),
      nama: (v.nama || '').trim(),
      kategori: v.kategori,
      deskripsiSingkat: v.deskripsiSingkat || '',
      tentang: v.tentang || '',
      visi: v.visi || '',
      misi: (v.misiText || '')
        .split('\n')
        .map((s: string) => s.trim())
        .filter((s: string) => s.length > 0),
      periode: v.periode || '',
      email: v.email || '',
      instagram: v.instagram || '',
      lokasiSekretariat: v.lokasiSekretariat || '',
      penanggungJawab: v.penanggungJawab || '',
      namaProdi: v.namaProdi || '',
      contactPerson: v.contactPerson || '',
      strukturOrganisasi: v.strukturOrganisasi || '',
      status: v.status,
      urutanTampil: Number(v.urutanTampil),
      pengurus: (this.pengurusArray.value || []).filter((p: any) => p.nama?.trim() || p.jabatan?.trim()),
      kegiatan: (this.kegiatanArray.value || []).filter((k: any) => k.judul?.trim() || k.tanggal),
      fotoGaleri: this.existingGaleri.map((g) => ({ path: g.path })),
    };
  }

  onSubmit(): void {
    if (this.saving) return;
    this.submitted = true;
    this.serverError = '';
    if (this.form.invalid || this.logoError || this.strukturError || this.galeriError) {
      this.form.markAllAsTouched();
      this.showToast('error', 'Periksa kembali isian form yang belum benar.');
      return;
    }
    this.saving = true;
    const payload = this.buildPayload();
    const done = (org: Organisasi) => {
      this.uploadPendingFiles(org.id).then((errors) => {
        this.saving = false;
        if (errors.length > 0) {
          this.serverError = `Data tersimpan, tetapi sebagian file gagal diunggah: ${errors.join(', ')}.`;
          this.showToast('error', 'Sebagian file gagal diunggah.');
          return;
        }
        this.showToast('success', `Organisasi "${org.nama}" berhasil disimpan.`);
        setTimeout(() => this.router.navigate(['/admin/ukm']), 600);
      });
    };
    const fail = (err: any) => {
      this.saving = false;
      this.serverError = err?.error?.message || 'Gagal menyimpan organisasi. Coba lagi nanti.';
      this.showToast('error', 'Gagal menyimpan organisasi.');
    };

    if (this.mode === 'tambah') {
      this.adminService.create(payload).subscribe({ next: done, error: fail });
    } else if (this.organisasiId) {
      this.adminService.update(this.organisasiId, payload).subscribe({ next: done, error: fail });
    }
  }

  private async uploadPendingFiles(id: number): Promise<string[]> {
    const errors: string[] = [];
    if (this.logoFile) {
      try {
        await firstValueFrom(this.adminService.uploadLogo(id, this.logoFile));
      } catch {
        errors.push('logo');
      }
    }
    if (this.strukturFile) {
      try {
        await firstValueFrom(this.adminService.uploadStruktur(id, this.strukturFile));
      } catch {
        errors.push('struktur organisasi');
      }
    }
    for (const pg of this.pendingGaleri) {
      try {
        await firstValueFrom(this.adminService.uploadGaleri(id, pg.file));
      } catch {
        errors.push(`galeri ${pg.file.name}`);
      }
    }
    return errors;
  }

  cancel(): void {
    this.router.navigate(['/admin/ukm']);
  }

  // ---------- Helpers ----------
  invalid(field: string): boolean {
    const c = this.form.get(field);
    return !!c && c.invalid && (c.touched || this.submitted);
  }

  invalidAt(path: string): boolean {
    const c = this.form.get(path);
    return !!c && c.invalid && (c.touched || this.submitted);
  }

  showToast(type: 'success' | 'error', message: string): void {
    this.toastType = type;
    this.toastMessage = message;
    this.toastShow = true;
    clearTimeout(this.toastTimer);
    this.toastTimer = setTimeout(() => (this.toastShow = false), 3500);
  }
}
