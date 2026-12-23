package ac.id.polinema.organisasi_backend.seeder;

import ac.id.polinema.organisasi_backend.dto.InformasiRequest;
import ac.id.polinema.organisasi_backend.repository.InformasiRepository;
import ac.id.polinema.organisasi_backend.service.InformasiService;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(2)
@Component
public class InformasiSeeder implements CommandLineRunner {

    private final InformasiRepository repo;
    private final InformasiService service;

    public InformasiSeeder(InformasiRepository repo, InformasiService service) {
        this.repo = repo;
        this.service = service;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) {
            return;
        }

        seed("BERITA", "Pendaftaran Beasiswa Unggulan Semester Genap 2026/2027",
            "pendaftaran-beasiswa-unggulan-semester-genap-2026-2027", "BEASISWA",
            "Ringkasan singkat informasi beasiswa, penyelenggara, dan persyaratan utama bagi mahasiswa aktif.",
            "<p>Pendaftaran Beasiswa Unggulan Semester Genap 2026/2027 dibuka bagi seluruh mahasiswa aktif Polinema PSDKU Lumajang yang memiliki prestasi akademik maupun non-akademik.</p><h3>Persyaratan</h3><ul><li>Mahasiswa aktif semester 2 sampai 8.</li><li>IPK minimal 3,25.</li><li>Melampirkan transkrip nilai dan surat rekomendasi.</li><li>Bersedia mengikuti program pembinaan prestasi.</li></ul><p>Berkas dikumpulkan ke Bagian Kemahasiswaan sebelum batas pendaftaran.</p>",
            LocalDate.of(2026, 12, 12), "assets/news/kuliahumum_2025.jpeg",
            LocalDate.of(2027, 1, 30), "Bagian Kemahasiswaan Polinema PSDKU Lumajang", "TAMPIL");

        seed("BERITA", "Jadwal Ujian Akhir Semester Ganjil 2026/2027",
            "jadwal-ujian-akhir-semester-ganjil-2026-2027", "AKADEMIK",
            "Ringkasan singkat terkait jadwal, ketentuan ruang ujian, dan tata tertib pelaksanaan UAS.",
            "<p>Ujian Akhir Semester Ganjil 2026/2027 dilaksanakan pada 4 hingga 15 Januari 2027. Mahasiswa diharapkan memeriksa jadwal masing-masing mata kuliah melalui portal akademik.</p><h3>Ketentuan</h3><ul><li>Kartu ujian wajib dibawa.</li><li>Hadir minimal 15 menit sebelum ujian dimulai.</li><li>Tidak diperbolehkan membawa perangkat elektronik tanpa izin pengawas.</li></ul>",
            LocalDate.of(2026, 12, 10), "assets/news/forum_discussion.jpg",
            null, "Bagian Akademik", "TAMPIL");

        seed("BERITA", "Pembukaan Rekrutmen Panitia Event Kampus",
            "pembukaan-rekrutmen-panitia-event-kampus", "KEMAHASISWAAN",
            "Ringkasan singkat kegiatan kemahasiswaan, syarat peserta, dan jadwal wawancara.",
            "<p>Rekrutmen panitia Event Kampus 2027 dibuka untuk mahasiswa yang bersemangat berorganisasi. Kegiatan ini menjadi wadah pengembangan keterampilan manajemen acara dan kerja sama tim.</p><h3>Syarat Peserta</h3><ul><li>Mahasiswa aktif Polinema PSDKU Lumajang.</li><li>Bersedia mengikuti seluruh rangkaian wawancara dan pelatihan.</li><li>Memiliki komitmen waktu yang baik.</li></ul>",
            LocalDate.of(2026, 12, 8), "assets/news/bunda_indah.jpeg",
            null, "BEM Polinema PSDKU Lumajang", "TAMPIL");

        seed("BERITA", "Penyesuaian Jam Layanan Administrasi Libur Akhir Tahun",
            "penyesuaian-jam-layanan-administrasi-libur-akhir-tahun", "UMUM",
            "Ringkasan singkat perubahan jam operasional loket akademik dan layanan kampus lainnya.",
            "<p>Selama periode libur akhir tahun, layanan administrasi akademik memiliki penyesuaian jam operasional. Layanan tatap muka dibuka pukul 08.00 sampai 14.00 WIB pada 29 Desember 2026 hingga 2 Januari 2027.</p><p>Layanan daring tetap dapat diakses melalui portal akademik.</p>",
            LocalDate.of(2026, 12, 5), "assets/news/Tax-Center-PSDKU.jpg",
            null, "Bagian Administrasi Umum", "TAMPIL");

        seed("PENGUMUMAN", "Pengumuman Yudisium Periode Desember 2026",
            "pengumuman-yudisium-periode-desember-2026", "AKADEMIK",
            "Pendaftaran yudisium periode Desember 2026 dibuka hingga 20 Desember 2026.",
            "<p>Mahasiswa yang telah menyelesaikan seluruh kewajiban akademik dapat mendaftar yudisium periode Desember 2026. Berkas pendaftaran diserahkan ke bagian akademik paling lambat 20 Desember 2026.</p><ul><li>Transkrip nilai akhir.</li><li>Bukti bebas pustaka.</li><li>Bukti bebas administrasi keuangan.</li></ul>",
            LocalDate.of(2026, 12, 3), "assets/news/kunjungan_bunda_indah.jpeg",
            LocalDate.of(2026, 12, 20), "Bagian Akademik", "TAMPIL");

        seed("BERITA", "Beasiswa KIP Kuliah Semester Genap 2026/2027",
            "beasiswa-kip-kuliah-semester-genap-2026-2027", "BEASISWA",
            "Pendaftaran Beasiswa KIP Kuliah dibuka bagi mahasiswa aktif yang memenuhi kriteria ekonomi dan akademik.",
            "<p>Beasiswa KIP Kuliah Semester Genap 2026/2027 kembali dibuka. Mahasiswa dapat melakukan pembaruan data dan mengunggah dokumen pendukung melalui laman resmi kampus.</p><h3>Dokumen Pendukung</h3><ul><li>Kartu Indonesia Pintar atau surat keterangan ekonomi.</li><li>Transkrip nilai semester terakhir.</li><li>Surat pernyataan tanggung jawab mutlak.</li></ul>",
            LocalDate.of(2026, 11, 28), "assets/news/kunjungan_bunda_indah2.jpeg",
            LocalDate.of(2027, 1, 15), "Bagian Kemahasiswaan", "TAMPIL");

        seed("BERITA", "Workshop Literasi Digital dan Keamanan Siber",
            "workshop-literasi-digital-dan-keamanan-siber", "AKADEMIK",
            "Workshop terbuka bagi mahasiswa untuk meningkatkan kemampuan literasi digital dan keamanan data.",
            "<p>Program Studi Teknologi Informasi menyelenggarakan Workshop Literasi Digital dan Keamanan Siber pada 18 Desember 2026 di Lab Komputer.</p><h3>Materi</h3><ul><li>Pengelolaan kata sandi dan autentikasi dua faktor.</li><li>Pengenalan phishing dan rekayasa sosial.</li><li>Dasar keamanan jaringan kampus.</li></ul>",
            LocalDate.of(2026, 11, 25), "assets/news/forum_discussion.jpg",
            null, "Program Studi Teknologi Informasi", "TAMPIL");

        seed("PENGUMUMAN", "Perubahan Penggunaan Ruang Kuliah Akhir Semester",
            "perubahan-penggunaan-ruang-kuliah-akhir-semester", "UMUM",
            "Informasi perubahan ruang kuliah pada pekan terakhir sebelum masa ujian akhir semester.",
            "<p>Sehubungan dengan persiapan pelaksanaan Ujian Akhir Semester, terdapat perubahan penggunaan beberapa ruang kuliah. Mahasiswa diminta memeriksa jadwal terbaru melalui portal akademik sebelum memasuki kelas.</p>",
            LocalDate.of(2026, 11, 20), "assets/news/Tax-Center-PSDKU.jpg",
            null, "Bagian Akademik", "TAMPIL");
    }

    private void seed(String jenis, String judul, String slug, String kategori, String ringkasan,
                      String konten, LocalDate tanggal, String gambar, LocalDate batas,
                      String penyelenggara, String status) {
        service.adminCreate(new InformasiRequest(
            jenis, judul, slug, kategori, ringkasan, konten, tanggal, gambar,
            batas, penyelenggara, status));
    }
}
