import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Organisasi } from './organisasi.service';

export interface Ringkasan {
  total: number;
  ditampilkan: number;
  draf: number;
}

export interface OrganisasiPayload {
  kode: string;
  nama: string;
  kategori: string;
  deskripsiSingkat: string;
  tentang: string;
  visi: string;
  misi: string[];
  periode: string;
  email: string;
  instagram: string;
  lokasiSekretariat: string;
  penanggungJawab: string;
  namaProdi: string;
  contactPerson: string;
  strukturOrganisasi: string;
  status: string;
  urutanTampil: number;
  pengurus: { nama: string; jabatan: string }[];
  kegiatan: { judul: string; tanggal: string }[];
  fotoGaleri: { path: string }[];
}

@Injectable({ providedIn: 'root' })
export class OrganisasiAdminService {
  private api = `${environment.apiUrl}/admin/organisasi`;
  private imageBase = `${environment.apiBase}/uploads/`;

  constructor(private http: HttpClient) {}

  imageUrl(path: string | null | undefined): string {
    if (!path) return 'assets/logo/logo_default.png';
    if (
      /^(https?:)?\/\//i.test(path) ||
      path.startsWith('data:') ||
      path.startsWith('assets/') ||
      path.startsWith('/assets/')
    ) {
      return path;
    }
    return this.imageBase + path;
  }

  list(q?: string | null, kategori?: string | null): Observable<Organisasi[]> {
    let params = new HttpParams();
    if (q) params = params.set('q', q);
    if (kategori) params = params.set('kategori', kategori);
    return this.http.get<Organisasi[]>(this.api, { params });
  }

  ringkasan(): Observable<Ringkasan> {
    return this.http.get<Ringkasan>(`${this.api}/ringkasan`);
  }

  getById(id: number): Observable<Organisasi> {
    return this.http.get<Organisasi>(`${this.api}/${id}`);
  }

  create(payload: OrganisasiPayload): Observable<Organisasi> {
    return this.http.post<Organisasi>(this.api, payload);
  }

  update(id: number, payload: OrganisasiPayload): Observable<Organisasi> {
    return this.http.put<Organisasi>(`${this.api}/${id}`, payload);
  }

  remove(id: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${id}`);
  }

  uploadLogo(id: number, file: File): Observable<Organisasi> {
    const fd = new FormData();
    fd.append('file', file);
    return this.http.post<Organisasi>(`${this.api}/${id}/logo`, fd);
  }

  uploadStruktur(id: number, file: File): Observable<Organisasi> {
    const fd = new FormData();
    fd.append('file', file);
    return this.http.post<Organisasi>(`${this.api}/${id}/struktur`, fd);
  }

  uploadGaleri(id: number, file: File): Observable<Organisasi> {
    const fd = new FormData();
    fd.append('file', file);
    return this.http.post<Organisasi>(`${this.api}/${id}/galeri`, fd);
  }

  deleteGaleri(organisasiId: number, galeriId: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${organisasiId}/galeri/${galeriId}`);
  }
}
