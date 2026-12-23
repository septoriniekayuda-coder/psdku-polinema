package ac.id.polinema.organisasi_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record InformasiRequest(
        String jenis,
        @NotBlank @Size(max = 255) String judul,
        String slug,
        String kategori,
        @Size(max = 600) String ringkasan,
        @NotBlank String konten,
        LocalDate tanggal,
        String gambar,
        LocalDate batasPendaftaran,
        @Size(max = 200) String penyelenggara,
        String status) {
}
