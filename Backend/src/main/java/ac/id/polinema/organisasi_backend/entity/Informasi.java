package ac.id.polinema.organisasi_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "informasi")
public class Informasi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private JenisInformasi jenis;

    @Column(nullable = false, length = 255)
    private String judul;

    @Column(nullable = false, length = 255, unique = true)
    private String slug;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private KategoriInformasi kategori;

    @Column(length = 600)
    private String ringkasan;

    @Column(columnDefinition = "TEXT")
    private String konten;

    @Column(nullable = false)
    private LocalDate tanggal;

    @Column(length = 500)
    private String gambar;

    private LocalDate batasPendaftaran;

    @Column(length = 200)
    private String penyelenggara;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private StatusInformasi status;

    @Column(nullable = false)
    private Integer view = 0;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        if (createdAt == null) createdAt = now;
        updatedAt = now;
        if (view == null) view = 0;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public JenisInformasi getJenis() { return jenis; }
    public void setJenis(JenisInformasi jenis) { this.jenis = jenis; }
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public KategoriInformasi getKategori() { return kategori; }
    public void setKategori(KategoriInformasi kategori) { this.kategori = kategori; }
    public String getRingkasan() { return ringkasan; }
    public void setRingkasan(String ringkasan) { this.ringkasan = ringkasan; }
    public String getKonten() { return konten; }
    public void setKonten(String konten) { this.konten = konten; }
    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }
    public String getGambar() { return gambar; }
    public void setGambar(String gambar) { this.gambar = gambar; }
    public LocalDate getBatasPendaftaran() { return batasPendaftaran; }
    public void setBatasPendaftaran(LocalDate batasPendaftaran) { this.batasPendaftaran = batasPendaftaran; }
    public String getPenyelenggara() { return penyelenggara; }
    public void setPenyelenggara(String penyelenggara) { this.penyelenggara = penyelenggara; }
    public StatusInformasi getStatus() { return status; }
    public void setStatus(StatusInformasi status) { this.status = status; }
    public Integer getView() { return view; }
    public void setView(Integer view) { this.view = view; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
