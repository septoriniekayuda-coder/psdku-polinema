package ac.id.polinema.organisasi_backend.dto;

public class RingkasanDto {

    private long total;
    private long ditampilkan;
    private long draf;

    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }
    public long getDitampilkan() { return ditampilkan; }
    public void setDitampilkan(long ditampilkan) { this.ditampilkan = ditampilkan; }
    public long getDraf() { return draf; }
    public void setDraf(long draf) { this.draf = draf; }
}
