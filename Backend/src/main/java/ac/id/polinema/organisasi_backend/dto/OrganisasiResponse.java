package ac.id.polinema.organisasi_backend.dto;

import java.time.LocalDate;
import java.util.List;

public class OrganisasiResponse {

    private Long id;
    private String kode;
    private String nama;
    private String kategori;
    private String deskripsiSingkat;
    private String tentang;
    private String visi;
    private List<String> misi;
    private String periode;
    private String logo;
    private String email;
    private String instagram;
    private String lokasiSekretariat;
    private String penanggungJawab;
    private String namaProdi;
    private String contactPerson;
    private String strukturOrganisasi;
    private String status;
    private Integer urutanTampil;
    private List<PengurusDto> pengurus;
    private List<KegiatanDto> kegiatan;
    private List<FotoGaleriDto> fotoGaleri;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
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
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getUrutanTampil() { return urutanTampil; }
    public void setUrutanTampil(Integer urutanTampil) { this.urutanTampil = urutanTampil; }
    public List<PengurusDto> getPengurus() { return pengurus; }
    public void setPengurus(List<PengurusDto> pengurus) { this.pengurus = pengurus; }
    public List<KegiatanDto> getKegiatan() { return kegiatan; }
    public void setKegiatan(List<KegiatanDto> kegiatan) { this.kegiatan = kegiatan; }
    public List<FotoGaleriDto> getFotoGaleri() { return fotoGaleri; }
    public void setFotoGaleri(List<FotoGaleriDto> fotoGaleri) { this.fotoGaleri = fotoGaleri; }
}
