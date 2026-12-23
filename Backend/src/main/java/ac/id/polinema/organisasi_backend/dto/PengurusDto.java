package ac.id.polinema.organisasi_backend.dto;

public class PengurusDto {

    private Long id;
    private String nama;
    private String jabatan;

    public PengurusDto() {}

    public PengurusDto(Long id, String nama, String jabatan) {
        this.id = id;
        this.nama = nama;
        this.jabatan = jabatan;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getJabatan() { return jabatan; }
    public void setJabatan(String jabatan) { this.jabatan = jabatan; }
}
