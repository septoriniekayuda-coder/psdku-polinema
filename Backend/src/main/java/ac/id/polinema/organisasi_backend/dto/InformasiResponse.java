package ac.id.polinema.organisasi_backend.dto;

import java.time.LocalDate;

public record InformasiResponse(
        Long id,
        String jenis,
        String judul,
        String slug,
        String kategori,
        String ringkasan,
        String konten,
        LocalDate tanggal,
        String gambar,
        LocalDate batasPendaftaran,
        String penyelenggara,
        String status,
        Integer view) {
}
