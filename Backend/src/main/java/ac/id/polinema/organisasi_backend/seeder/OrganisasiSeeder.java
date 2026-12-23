package ac.id.polinema.organisasi_backend.seeder;

import ac.id.polinema.organisasi_backend.dto.KategoriDto;
import ac.id.polinema.organisasi_backend.dto.OrganisasiRequest;
import ac.id.polinema.organisasi_backend.dto.OrganisasiResponse;
import ac.id.polinema.organisasi_backend.dto.PengurusDto;
import ac.id.polinema.organisasi_backend.dto.StatusDto;
import ac.id.polinema.organisasi_backend.service.OrganisasiService;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Component
public class OrganisasiSeeder implements CommandLineRunner {

    private final OrganisasiService service;

    public OrganisasiSeeder(OrganisasiService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) throws Exception {
        long total = service.ringkasan().getTotal();
        if (total > 0) {
            return;
        }

        seed("BEM", "Badan Eksekutif Mahasiswa", KategoriDto.EKSEKUTIF, StatusDto.TAMPIL, 1,
            "Badan eksekutif mahasiswa tertinggi yang menjadi penghubung antara mahasiswa dan pihak akademik.",
            "BEM Polinema PSDKU Lumajang wadah aspirasi mahasiswa.",
            "Menjadi badan eksekutif yang unggul dan berintegritas.",
            List.of("Mampu menampung aspirasi mahasiswa", "Mengelola kegiatan kemahasiswaan", "Menjaga kerjasama dengan pimpinan kampus"),
            "2025/2026", "bem@polinema.ac.id", "@bem_polinema", "Gedung Rektorat Lantai 2",
            List.of(new PengurusDto(null, "Andi Saputra", "Ketua Umum"), new PengurusDto(null, "Budi Wijaya", "Wakil Ketua")),
            "assets/logo/logo_bem.png");

        seed("HMTI", "Himpunan Mahasiswa Teknologi Informasi", KategoriDto.HIMPUNAN, StatusDto.TAMPIL, 2,
            "Himpunan mahasiswa di bidang teknologi informasi dan komputer.",
            "HMTI mengembangkan hard skill dan soft skill mahasiswa IT.",
            "Menjadi himpunan unggul dalam pengembangan teknologi informasi.",
            List.of("Pelatihan programming berkala", "Webinar teknologi", "Lomba IT tingkat nasional"),
            "2025/2026", "hmti@polinema.ac.id", "@hmti_polinema", "Gedung AS Lantai 1",
            List.of(new PengurusDto(null, "Citra Lestari", "Ketua"), new PengurusDto(null, "Dedi Setiawan", "Sekretaris")),
            "assets/logo/logo_hmti.png");

        seed("HMSI", "Himpunan Mahasiswa Sipil", KategoriDto.HIMPUNAN, StatusDto.TAMPIL, 3,
            "Himpunan mahasiswa teknik sipil, arsitektur, dan konstruksi.",
            "HMSI bertujuan meningkatkan kompetensi teknis mahasiswa teknik sipil.",
            "Menjadi himpunan yang menghasilkan lulusan unggul dan kompeten.",
            List.of("Kunjungan proyek", "Seminar struktur", "Pelatihan AutoCAD"),
            "2025/2026", "hmsi@polinema.ac.id", "@hmsi_polinema", "Gedung Teknik Lantai 2",
            List.of(new PengurusDto(null, "Eka Putri", "Ketua")),
            "assets/logo/logo_hms.png");

        seed("HMA", "Himpunan Mahasiswa Akuntansi", KategoriDto.HIMPUNAN, StatusDto.TAMPIL, 4,
            "Himpunan mahasiswa akuntansi mengembangkan wawasan softskill dan hardskill.",
            "HMA memaksimalkan potensi mahasiswa akuntansi melalui pelatihan dan seminar.",
            "Menjadi wadah pengembangan profesional keuangan dan akuntansi.",
            List.of("Pelatihan pajak", "Seminar keuangan", "Lomba akuntansi regional"),
            "2025/2026", "hma@polinema.ac.id", "@hma_polinema", "Gedung Ekonomi Lantai 1",
            List.of(new PengurusDto(null, "Fajar Nugroho", "Ketua")),
            "assets/logo/logo_hma.png");

        seed("UKM-O", "UKM Olahraga", KategoriDto.UKM, StatusDto.TAMPIL, 5,
            "Unit kegiatan mahasiswa olahraga menampung bakat dan prestasi atletik.",
            "UKM Olahraga mengatur latihan dan pertandingan antar fakultas.",
            "Menjadi UKM olahraga terbaik di kalangan perguruan tinggi.",
            List.of("Latihan bulu tangkis", "Turnamen sepak bola", "Pekan olahraga mahasiswa"),
            "2025/2026", "ukmolahraga@polinema.ac.id", "@ukmolahraga_polinema", "Lapangan Olahraga",
            List.of(new PengurusDto(null, "Gita Permata", "Ketua")),
            "assets/logo/logo_ukm_olahraga.png");

        seed("UKM-SB", "UKM Seni dan Budaya", KategoriDto.UKM, StatusDto.TAMPIL, 6,
            "UKM yang mengelola kegiatan seni rupa, musik, tari, dan budaya.",
            "Seni dan Budaya melestarikan budaya melalui karya seni.",
            "Menjadi pelestarian budaya dan kreativitas seni mahasiswa.",
            List.of("Latihan tari tradisional", "Pameran seni rupa", "Pertunjukan musik"),
            "2025/2026", "ukmseni@polinema.ac.id", "@ukmseni_polinema", "Gedung Seni",
            List.of(new PengurusDto(null, "Hana Rina", "Ketua")),
            "assets/logo/logo_ukm_seni.png");

        seed("UKM-K", "UKM Kerohanian", KategoriDto.UKM, StatusDto.TAMPIL, 7,
            "UKM kerohanian menampung kegiatan keagamaan dan spiritual mahasiswa.",
            "UKM Kerohanian mengadakan pengajian dan sosialisasi keagamaan.",
            "Menjadi wadah pembinaan rohani mahasiswa.",
            List.of("Pengajian rutin", "Pekan kerohanian", "Bakti sosial"),
            "2025/2026", "ukmkerohanian@polinema.ac.id", "@ukmkerohanian_polinema", "Masjid Kampus",
            List.of(new PengurusDto(null, "Irvan Maulana", "Ketua")),
            "assets/logo/logo_ukm_kerohanian.png");

        seed("UKM-J", "UKM Jurnalistik", KategoriDto.UKM, StatusDto.TAMPIL, 8,
            "UKM jurnalistik melatih mahasiswa dalam menulis, wawancara, dan menyunting berita.",
            "UKM Jurnalistik menghasilkan media informasi kampus.",
            "Menjadi sarana literasi dan jurnalisme mahasiswa terpercaya.",
            List.of("Pelatihan penulisan berita", "Wawancara media", "Penerbitan majalah dinding"),
            "2025/2026", "ukmjurnalistik@polinema.ac.id", "@ukmjurnalistik_polinema", "Gedung Perpustakaan Lantai 3",
            List.of(new PengurusDto(null, "Dewi Safitri", "Ketua")),
            "assets/logo/logo_ukm_jurnalistik.png");

        seed("UKM-R", "UKM Robotik", KategoriDto.UKM, StatusDto.DRAF, 9,
            "UKM robotik mengembangkan karya robot dan otomasi mahasiswa.",
            "UKM Robotik menampung minat mahasiswa di bidang otomatisasi dan robotic.",
            "Menjadi wadah inovasi robotik mahasiswa.",
            List.of("Pelatihan pemrograman mikrokontroler", "Pembuatan robot", "Lomba robotik"),
            "2025/2026", "ukmrobotik@polinema.ac.id", "@ukmrobotik_polinema", "Gedung Teknik Elektro Lantai 2",
            List.of(new PengurusDto(null, "Raka Aditya", "Ketua")),
            "assets/logo/logo_ukm_robotik.png");
    }

    private void seed(String kode, String nama, KategoriDto kategori, StatusDto status, int urutan,
            String deskripsiSingkat, String tentang, String visi, List<String> misi, String periode,
            String email, String instagram, String lokasiSekretariat,
            List<PengurusDto> pengurus, String logo) {
        OrganisasiRequest req = new OrganisasiRequest();
        req.setKode(kode);
        req.setNama(nama);
        req.setKategori(kategori);
        req.setDeskripsiSingkat(deskripsiSingkat);
        req.setTentang(tentang);
        req.setVisi(visi);
        req.setMisi(misi);
        req.setPeriode(periode);
        req.setEmail(email);
        req.setInstagram(instagram);
        req.setLokasiSekretariat(lokasiSekretariat);
        req.setStatus(status);
        req.setUrutanTampil(urutan);
        req.setPengurus(pengurus);
        req.setKegiatan(List.of());
        req.setFotoGaleri(List.of());
        OrganisasiResponse created = service.adminCreate(req);
        service.setLogo(created.getId(), logo);
    }
}
