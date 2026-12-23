package ac.id.polinema.organisasi_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

public class OrganisasiRequest {

    @NotBlank
    @Size(max = 100)
    private String kode;

    @NotBlank
    @Size(max = 150)
    private String nama;

    @NotNull
    private KategoriDto kategori;

    @Size(max = 500)
    private String deskripsiSingkat;

    @Size(max = 4000)
    private String tentang;

    @Size(max = 4000)
    private String visi;

    private List<String> misi;

    @Size(max = 100)
    private String periode;

    @Size(max = 150)
    @Email
    private String email;

    @Size(max = 150)
    private String instagram;

    @Size(max = 255)
    private String lokasiSekretariat;

    @Size(max = 150)
    private String penanggungJawab;

    @Size(max = 150)
    private String namaProdi;

    @Size(max = 150)
    private String contactPerson;

    @Size(max = 255)
    private String strukturOrganisasi;

    @NotNull
    private StatusDto status;

    @NotNull
    private Integer urutanTampil;

    private List<PengurusDto> pengurus;

    private List<KegiatanDto> kegiatan;

    private List<FotoGaleriDto> fotoGaleri;

    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public KategoriDto getKategori() { return kategori; }
    public void setKategori(KategoriDto kategori) { this.kategori = kategori; }
    public String getDeskripsiSingkat() { return deskripsiSingkat; }
    public void setDeskripsiSingkat(String deskripsiSingkat) { this.deskripsiSingkat = deskripsiSingkat; }
    public String getTentang() { return tentang; }
    public void setTentang(String tentang) { this.tentang = tentang; }
    public String getVisi() { return visi; }
    public void setVisi(String visi) { this.visi = visi; }
    public List<String> getMisi() { return misi; }
    public void setMisi(List<String> misi) { this.misi = misi; }
    public String getPeriode() { return periode; }
    public void setPeriode(String periode) { this.periode = periode; }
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
    public StatusDto getStatus() { return status; }
    public void setStatus(StatusDto status) { this.status = status; }
    public Integer getUrutanTampil() { return urutanTampil; }
    public void setUrutanTampil(Integer urutanTampil) { this.urutanTampil = urutanTampil; }
    public List<PengurusDto> getPengurus() { return pengurus; }
    public void setPengurus(List<PengurusDto> pengurus) { this.pengurus = pengurus; }
    public List<KegiatanDto> getKegiatan() { return kegiatan; }
    public void setKegiatan(List<KegiatanDto> kegiatan) { this.kegiatan = kegiatan; }
    public List<FotoGaleriDto> getFotoGaleri() { return fotoGaleri; }
    public void setFotoGaleri(List<FotoGaleriDto> fotoGaleri) { this.fotoGaleri = fotoGaleri; }
}
