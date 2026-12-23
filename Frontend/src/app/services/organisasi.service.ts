import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface Pengurus {
  id: number;
  nama: string;
  jabatan: string;
}

export interface Kegiatan {
  id: number;
  judul: string;
  tanggal: string;
}

export interface FotoGaleri {
  id: number;
  path: string;
}

export interface Organisasi {
  id: number;
  kode: string;
  nama: string;
  kategori: string;
  deskripsiSingkat: string;
  tentang: string;
  visi: string;
  misi: string[];
  periode: string;
  logo: string;
  email: string;
  instagram: string;
  lokasiSekretariat: string;
  penanggungJawab: string;
  namaProdi: string;
  contactPerson: string;
  strukturOrganisasi: string;
  status: string;
  urutanTampil: number;
  pengurus: Pengurus[];
  kegiatan: Kegiatan[];
  fotoGaleri: FotoGaleri[];
}

export interface OrganisasiView {
  id: number;
  name: string;
  shortName: string;
  description: string;
  logo: string;
  bannerImage: string;
  tentang: string;
  visi: string;
  mission: string[];
  leaders: { name: string; role: string; photo: string }[];
  events: { title: string; date: string; description: string; image: string }[];
  galeri: string[];
  contact: { instagram: string; email: string; location: string };
}

const DEFAULT_IMAGE = 'assets/logo/logo_default.png';

const LOGO_BY_KODE: Record<string, string> = {
  BEM: 'assets/logo/logo_bem.png',
  HMTI: 'assets/logo/logo_hmti.png',
  HMSI: 'assets/logo/logo_hms.png',
  HMA: 'assets/logo/logo_hma.png',
  HMM: 'assets/logo/logo_hmm.png',
  MAPALA: 'assets/logo/logo_mapala.png',
  WIRARAJA: 'assets/logo/logo_wiraraja.png',
  'UKM-O': 'assets/logo/logo_ukm_olahraga.png',
  'UKM-SB': 'assets/logo/logo_ukm_seni.png',
  'UKM-K': 'assets/logo/logo_ukm_kerohanian.png',
  'UKM-J': 'assets/logo/logo_ukm_jurnalistik.png',
  'UKM-R': 'assets/logo/logo_ukm_robotik.png',
};

const LEADER_PHOTOS = ['assets/man-avatar.jpg', 'assets/woman-avatar.png'];
const EVENT_IMAGE = 'assets/bahan/prastudi.JPG';

@Injectable({ providedIn: 'root' })
export class OrganisasiService {
  private api = `${environment.apiUrl}/organisasi`;
  private imageBase = `${environment.apiBase}/uploads/`;

  constructor(private http: HttpClient) {}

  defaultLogoFor(kode?: string | null): string {
    if (kode && LOGO_BY_KODE[kode]) return LOGO_BY_KODE[kode];
    return DEFAULT_IMAGE;
  }

  imageUrl(path: string | null | undefined, kode?: string | null): string {
    const fallback = this.defaultLogoFor(kode);
    if (!path) return fallback;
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

  list(kategori?: string | null): Observable<Organisasi[]> {
    let url = this.api;
    if (kategori) {
      url += `?kategori=${encodeURIComponent(kategori)}`;
    }
    return this.http.get<Organisasi[]>(url);
  }

  getById(id: number): Observable<Organisasi> {
    return this.http.get<Organisasi>(`${this.api}/${id}`);
  }

  toView(org: Organisasi): OrganisasiView {
    const logo = this.imageUrl(org.logo, org.kode);
    return {
      id: org.id,
      name: org.nama,
      shortName: org.kode,
      description: org.deskripsiSingkat || org.tentang || '',
      logo,
      bannerImage: logo,
      tentang: org.tentang || '',
      visi: org.visi || '',
      mission: org.misi || [],
      leaders: (org.pengurus || []).map((p, i) => ({
        name: p.nama,
        role: p.jabatan,
        photo: LEADER_PHOTOS[i % LEADER_PHOTOS.length],
      })),
      events: (org.kegiatan || []).map((k) => ({
        title: k.judul,
        date: k.tanggal,
        description: '',
        image: EVENT_IMAGE,
      })),
      galeri: (org.fotoGaleri || []).map((g) => this.imageUrl(g.path)),
      contact: {
        instagram: org.instagram || '-',
        email: org.email || '-',
        location: org.lokasiSekretariat || '-',
      },
    };
  }
}
