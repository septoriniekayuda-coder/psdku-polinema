package ac.id.polinema.organisasi_backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "organisasi")
public class Organisasi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100, unique = true)
    private String kode;

    @NotBlank
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String nama;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Kategori kategori;

    @Size(max = 500)
    @Column(length = 500)
    private String deskripsiSingkat;

    @Size(max = 4000)
    @Column(columnDefinition = "TEXT")
    private String tentang;

    @Size(max = 4000)
    @Column(columnDefinition = "TEXT")
    private String visi;

    @Size(max = 4000)
    @Column(columnDefinition = "TEXT")
    private String misi;

    @Size(max = 100)
    @Column(length = 100)
    private String periode;

    @Column(length = 255)
    private String logo;

    @Size(max = 150)
    @Email
    @Column(length = 150)
    private String email;

    @Size(max = 150)
    @Column(length = 150)
    private String instagram;

    @Size(max = 255)
    @Column(length = 255)
    private String lokasiSekretariat;

    @Size(max = 150)
    @Column(length = 150)
    private String penanggungJawab;

    @Size(max = 150)
    @Column(length = 150)
    private String namaProdi;

    @Size(max = 150)
    @Column(length = 150)
    private String contactPerson;

    @Column(length = 255)
    private String strukturOrganisasi;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Status status;

    @NotNull
    @Column(nullable = false)
    private Integer urutanTampil;

    @OneToMany(mappedBy = "organisasi", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pengurus> pengurus = new ArrayList<>();

    @OneToMany(mappedBy = "organisasi", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Kegiatan> kegiatan = new ArrayList<>();

    @OneToMany(mappedBy = "organisasi", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FotoGaleri> fotoGaleri = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public Kategori getKategori() { return kategori; }
    public void setKategori(Kategori kategori) { this.kategori = kategori; }
    public String getDeskripsiSingkat() { return deskripsiSingkat; }
    public void setDeskripsiSingkat(String deskripsiSingkat) { this.deskripsiSingkat = deskripsiSingkat; }
    public String getTentang() { return tentang; }
    public void setTentang(String tentang) { this.tentang = tentang; }
    public String getVisi() { return visi; }
    public void setVisi(String visi) { this.visi = visi; }
    public String getMisi() { return misi; }
    public void setMisi(String misi) { this.misi = misi; }
    public String getPeriode() { return periode; }
    public void setPeriode(String periode) { this.periode = periode; }
    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getInstagram() { return instagram; }
    public void setInstagram(String instagram) { this.instagram = instagram; }
    public String getLokasiSekretariat() { return lokasiSekretariat; }
    public void setLokasiSekretariat(String lokasiSekretariat) { this.lokasiSekretariat = lokasiSekretariat; }
    public String getPenanggungJawab() { return penanggungJawab; }
    public void setPenanggungJawab(String penanggungJawab) { this.penanggungJawab = penanggungJawab; }
    public String getNamaProdi() { return namaProdi; }
    public void setNamaProdi(String namaProdi) { this.namaProdi = namaProdi; }
    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
    public String getStrukturOrganisasi() { return strukturOrganisasi; }
    public void setStrukturOrganisasi(String strukturOrganisasi) { this.strukturOrganisasi = strukturOrganisasi; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Integer getUrutanTampil() { return urutanTampil; }
    public void setUrutanTampil(Integer urutanTampil) { this.urutanTampil = urutanTampil; }
    public List<Pengurus> getPengurus() { return pengurus; }
    public void setPengurus(List<Pengurus> pengurus) { this.pengurus = pengurus; }
    public List<Kegiatan> getKegiatan() { return kegiatan; }
    public void setKegiatan(List<Kegiatan> kegiatan) { this.kegiatan = kegiatan; }
    public List<FotoGaleri> getFotoGaleri() { return fotoGaleri; }
    public void setFotoGaleri(List<FotoGaleri> fotoGaleri) { this.fotoGaleri = fotoGaleri; }
}
