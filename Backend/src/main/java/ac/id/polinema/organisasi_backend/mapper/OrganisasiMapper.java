package ac.id.polinema.organisasi_backend.mapper;

import ac.id.polinema.organisasi_backend.dto.KegiatanDto;
import ac.id.polinema.organisasi_backend.dto.OrganisasiRequest;
import ac.id.polinema.organisasi_backend.dto.OrganisasiResponse;
import ac.id.polinema.organisasi_backend.dto.PengurusDto;
import ac.id.polinema.organisasi_backend.dto.FotoGaleriDto;
import ac.id.polinema.organisasi_backend.entity.Kegiatan;
import ac.id.polinema.organisasi_backend.entity.Organisasi;
import ac.id.polinema.organisasi_backend.entity.Pengurus;
import ac.id.polinema.organisasi_backend.entity.FotoGaleri;
import java.util.List;
import java.util.stream.Collectors;

public class OrganisasiMapper {

    public static Organisasi toEntity(OrganisasiRequest req) {
        Organisasi e = new Organisasi();
        e.setKode(req.getKode());
        e.setNama(req.getNama());
        e.setKategori(ac.id.polinema.organisasi_backend.entity.Kategori.valueOf(req.getKategori().name()));
        e.setDeskripsiSingkat(req.getDeskripsiSingkat());
        e.setTentang(req.getTentang());
        e.setVisi(req.getVisi());
        e.setMisi(join(req.getMisi()));
        e.setPeriode(req.getPeriode());
        e.setEmail(req.getEmail());
        e.setInstagram(req.getInstagram());
        e.setLokasiSekretariat(req.getLokasiSekretariat());
        e.setPenanggungJawab(req.getPenanggungJawab());
        e.setNamaProdi(req.getNamaProdi());
        e.setContactPerson(req.getContactPerson());
        e.setStrukturOrganisasi(req.getStrukturOrganisasi());
        e.setStatus(ac.id.polinema.organisasi_backend.entity.Status.valueOf(req.getStatus().name()));
        e.setUrutanTampil(req.getUrutanTampil());

        List<Pengurus> pengurus = req.getPengurus() == null ? List.of() :
            req.getPengurus().stream().map(p -> {
                Pengurus x = new Pengurus();
                x.setNama(p.getNama());
                x.setJabatan(p.getJabatan());
                x.setOrganisasi(e);
                return x;
            }).collect(Collectors.toList());
        e.setPengurus(pengurus);

        List<Kegiatan> kegiatan = req.getKegiatan() == null ? List.of() :
            req.getKegiatan().stream().map(k -> {
                Kegiatan x = new Kegiatan();
                x.setJudul(k.getJudul());
                x.setTanggal(k.getTanggal());
                x.setOrganisasi(e);
                return x;
            }).collect(Collectors.toList());
        e.setKegiatan(kegiatan);

        List<FotoGaleri> galeri = req.getFotoGaleri() == null ? List.of() :
            req.getFotoGaleri().stream().map(g -> {
                FotoGaleri x = new FotoGaleri();
                x.setPath(g.getPath());
                x.setOrganisasi(e);
                return x;
            }).collect(Collectors.toList());
        e.setFotoGaleri(galeri);

        return e;
    }

    public static OrganisasiResponse toResponse(Organisasi e) {
        OrganisasiResponse r = new OrganisasiResponse();
        r.setId(e.getId());
        r.setKode(e.getKode());
        r.setNama(e.getNama());
        r.setKategori(e.getKategori() == null ? null : e.getKategori().name());
        r.setDeskripsiSingkat(e.getDeskripsiSingkat());
        r.setTentang(e.getTentang());
        r.setVisi(e.getVisi());
        r.setMisi(split(e.getMisi()));
        r.setPeriode(e.getPeriode());
        r.setLogo(e.getLogo());
        r.setEmail(e.getEmail());
        r.setInstagram(e.getInstagram());
        r.setLokasiSekretariat(e.getLokasiSekretariat());
        r.setPenanggungJawab(e.getPenanggungJawab());
        r.setNamaProdi(e.getNamaProdi());
        r.setContactPerson(e.getContactPerson());
        r.setStrukturOrganisasi(e.getStrukturOrganisasi());
        r.setStatus(e.getStatus() == null ? null : e.getStatus().name());
        r.setUrutanTampil(e.getUrutanTampil());

        r.setPengurus(e.getPengurus() == null ? List.of() :
            e.getPengurus().stream().map(p -> {
                PengurusDto d = new PengurusDto();
                d.setId(p.getId());
                d.setNama(p.getNama());
                d.setJabatan(p.getJabatan());
                return d;
            }).collect(Collectors.toList()));

        r.setKegiatan(e.getKegiatan() == null ? List.of() :
            e.getKegiatan().stream().map(k -> {
                KegiatanDto d = new KegiatanDto();
                d.setId(k.getId());
                d.setJudul(k.getJudul());
                d.setTanggal(k.getTanggal());
                return d;
            }).collect(Collectors.toList()));

        r.setFotoGaleri(e.getFotoGaleri() == null ? List.of() :
            e.getFotoGaleri().stream().map(g -> {
                FotoGaleriDto d = new FotoGaleriDto();
                d.setId(g.getId());
                d.setPath(g.getPath());
                return d;
            }).collect(Collectors.toList()));

        return r;
    }

    public static void copyToEntity(OrganisasiRequest req, Organisasi e) {
        e.setKode(req.getKode());
        e.setNama(req.getNama());
        e.setKategori(ac.id.polinema.organisasi_backend.entity.Kategori.valueOf(req.getKategori().name()));
        e.setDeskripsiSingkat(req.getDeskripsiSingkat());
        e.setTentang(req.getTentang());
        e.setVisi(req.getVisi());
        e.setMisi(join(req.getMisi()));
        e.setPeriode(req.getPeriode());
        e.setEmail(req.getEmail());
        e.setInstagram(req.getInstagram());
        e.setLokasiSekretariat(req.getLokasiSekretariat());
        e.setPenanggungJawab(req.getPenanggungJawab());
        e.setNamaProdi(req.getNamaProdi());
        e.setContactPerson(req.getContactPerson());
        e.setStrukturOrganisasi(req.getStrukturOrganisasi());
        e.setStatus(ac.id.polinema.organisasi_backend.entity.Status.valueOf(req.getStatus().name()));
        e.setUrutanTampil(req.getUrutanTampil());
    }

    private static String join(List<String> misi) {
        if (misi == null) return null;
        return String.join("\n", misi);
    }

    private static List<String> split(String misi) {
        if (misi == null || misi.isBlank()) return List.of();
        return List.of(misi.split("\n"));
    }
}
