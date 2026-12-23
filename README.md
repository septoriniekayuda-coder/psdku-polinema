# Polinema PSDKU Lumajang — Modul Organisasi Mahasiswa

Backend Spring Boot (`organisasi-backend/`) + frontend Angular (`Frontend/`) untuk fitur Organisasi Mahasiswa (BEM, himpunan, UKM): halaman publik daftar/detail dan halaman admin kelola data.

## Cara Menjalankan Backend

Prasyarat: JDK 21+, PostgreSQL (buat database `polinema_full`), Maven (pakai wrapper `mvnw`).

1. Sesuaikan kredensial di `organisasi-backend/src/main/resources/application.properties`:
   `spring.datasource.url/username/password`, `app.upload-dir=uploads`.
2. Jalankan (pilih salah satu) dari folder `organisasi-backend/`:
   - Dev: `.\mvnw.cmd spring-boot:run` (Windows) / `./mvnw spring-boot:run` (Linux/macOS)
   - Jar: `.\mvnw.cmd -DskipTests package` lalu `java -jar target\organisasi-backend-0.0.1-SNAPSHOT.jar`
3. Backend jalan di `http://localhost:8080`. Tabel dibuat otomatis (`ddl-auto=update`); seeder mengisi 9 organisasi saat tabel kosong (Robotik berstatus `DRAF`).
4. File unggahan disimpan di `app.upload-dir` dan disajikan lewat `/uploads/**`.

## Cara Menjalankan Frontend

Prasyarat: Node.js 18+.

1. Dari folder `Frontend/`: `npm install` (sekali saja).
2. Jalankan: `npm start` (`ng serve`) → `http://localhost:4200`.
3. URL API diatur di `Frontend/src/environments/environment.ts` (`apiUrl`,
   `apiBase`); pastikan backend jalan di port 8080 agar CORS (origin
   `http://localhost:4200`) dan gambar `/uploads/**` bekerja.

## Daftar Endpoint

Base URL: `http://localhost:8080`. Error selalu JSON seragam
`{ timestamp, status, error, message, path }`. CORS mengizinkan origin
`http://localhost:4200`. Kategori: `EKSEKUTIF | HIMPUNAN | UKM`.
Status publikasi: `TAMPIL | DRAF`. `misi` dikirim/diterima sebagai array
string (satu poin per baris berisi newline di database).

### Publik

| Method | Endpoint | Keterangan |
|---|---|---|
| GET | `/api/organisasi?kategori=UKM` | Daftar hanya `TAMPIL`, urut `urutanTampil`; `kategori` opsional |
| GET | `/api/organisasi/{id}` | Detail satu organisasi (hanya `TAMPIL`, selain itu 404) |

### Admin

| Method | Endpoint | Keterangan |
|---|---|---|
| GET | `/api/admin/organisasi?q=&kategori=` | Daftar semua status; `q` cari nama/kode/email/instagram |
| GET | `/api/admin/organisasi/ringkasan` | `{ total, ditampilkan, draf }` |
| GET | `/api/admin/organisasi/{id}` | Detail (termasuk `DRAF`) |
| POST | `/api/admin/organisasi` | Tambah; body JSON `OrganisasiRequest` (validasi Bean) |
| PUT | `/api/admin/organisasi/{id}` | Ubah; pengurus & kegiatan diganti sesuai body |
| DELETE | `/api/admin/organisasi/{id}` | Hapus beserta pengurus, kegiatan, galeri |
| POST | `/api/admin/organisasi/{id}/logo` | Unggah logo (multipart `file`, PNG/JPG maks 5MB, nama UUID) |
| POST | `/api/admin/organisasi/{id}/galeri` | Tambah foto galeri (multipart `file`) |
| DELETE | `/api/admin/organisasi/{id}/galeri/{galeriId}` | Hapus satu foto galeri |

File tersaji statis di `GET /uploads/{namaFile}`.

Halaman frontend terkait: publik `/ukm-page` (daftar + filter kategori) dan
`/ukm-detail/{id}`; admin `/admin/ukm` (daftar), `/admin/ukm/tambah`,
`/admin/ukm/{id}/ubah` (form).
