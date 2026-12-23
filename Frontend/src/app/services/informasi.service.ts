import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Informasi, InformasiPage, InformasiRequest } from '../models/informasi.model';

@Injectable({ providedIn: 'root' })
export class InformasiService {
  private readonly api = `${environment.apiUrl}/informasi`;
  private readonly adminApi = `${environment.apiUrl}/admin/informasi`;

  constructor(private http: HttpClient) {}

  getPublic(params: {
    q?: string;
    kategori?: string;
    jenis?: string;
    page?: number;
    size?: number;
  }): Observable<InformasiPage> {
    let hp = new HttpParams();
    if (params.q) hp = hp.set('q', params.q);
    if (params.kategori) hp = hp.set('kategori', params.kategori);
    if (params.jenis) hp = hp.set('jenis', params.jenis);
    if (params.page !== undefined) hp = hp.set('page', params.page);
    if (params.size !== undefined) hp = hp.set('size', params.size);
    return this.http.get<InformasiPage>(this.api, { params: hp });
  }

  getBySlug(slug: string): Observable<Informasi> {
    return this.http.get<Informasi>(`${this.api}/slug/${encodeURIComponent(slug)}`);
  }

  incrementView(id: number): Observable<{ view: number }> {
    return this.http.post<{ view: number }>(`${this.api}/${id}/view`, {});
  }

  adminList(params: {
    q?: string;
    kategori?: string;
    jenis?: string;
    status?: string;
  }): Observable<Informasi[]> {
    let hp = new HttpParams();
    if (params.q) hp = hp.set('q', params.q);
    if (params.kategori) hp = hp.set('kategori', params.kategori);
    if (params.jenis) hp = hp.set('jenis', params.jenis);
    if (params.status) hp = hp.set('status', params.status);
    return this.http.get<Informasi[]>(this.adminApi, { params: hp });
  }

  adminGet(id: number): Observable<Informasi> {
    return this.http.get<Informasi>(`${this.adminApi}/${id}`);
  }

  create(body: InformasiRequest): Observable<Informasi> {
    return this.http.post<Informasi>(this.adminApi, body);
  }

  update(id: number, body: InformasiRequest): Observable<Informasi> {
    return this.http.put<Informasi>(`${this.adminApi}/${id}`, body);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.adminApi}/${id}`);
  }

  upload(file: File): Observable<{ url: string }> {
    const fd = new FormData();
    fd.append('file', file);
    return this.http.post<{ url: string }>(`${this.adminApi}/upload`, fd);
  }
}
