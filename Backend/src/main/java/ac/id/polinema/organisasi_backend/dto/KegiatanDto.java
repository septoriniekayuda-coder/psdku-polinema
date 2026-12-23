package ac.id.polinema.organisasi_backend.dto;

import java.time.LocalDate;

public class KegiatanDto {

    private Long id;
    private String judul;
    private LocalDate tanggal;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }
    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }
}
