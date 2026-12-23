export interface Informasi {
  id: number;
  jenis: 'BERITA' | 'PENGUMUMAN';
  judul: string;
  slug: string;
  kategori: 'AKADEMIK' | 'KEMAHASISWAAN' | 'BEASISWA' | 'UMUM';
  ringkasan?: string | null;
  konten: string;
  tanggal: string;
  gambar?: string | null;
  batasPendaftaran?: string | null;
  penyelenggara?: string | null;
  status: 'TAMPIL' | 'DRAF';
  view: number;
}

export interface InformasiRequest {
  jenis: string;
  judul: string;
  slug?: string;
  kategori: string;
  ringkasan?: string;
  konten: string;
  tanggal: string;
  gambar?: string;
  batasPendaftaran?: string | null;
  penyelenggara?: string | null;
  status: string;
}

export interface InformasiPage {
  content: Informasi[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
}
