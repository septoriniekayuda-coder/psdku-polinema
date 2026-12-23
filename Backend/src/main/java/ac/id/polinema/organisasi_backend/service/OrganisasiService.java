package ac.id.polinema.organisasi_backend.service;

import ac.id.polinema.organisasi_backend.dto.KategoriDto;
import ac.id.polinema.organisasi_backend.dto.OrganisasiRequest;
import ac.id.polinema.organisasi_backend.dto.OrganisasiResponse;
import ac.id.polinema.organisasi_backend.dto.RingkasanDto;
import ac.id.polinema.organisasi_backend.dto.StatusDto;
import ac.id.polinema.organisasi_backend.entity.Kategori;
import ac.id.polinema.organisasi_backend.entity.Organisasi;
import ac.id.polinema.organisasi_backend.entity.Status;
import ac.id.polinema.organisasi_backend.exception.ResourceNotFoundException;
import ac.id.polinema.organisasi_backend.mapper.OrganisasiMapper;
import ac.id.polinema.organisasi_backend.repository.OrganisasiRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrganisasiService {

    private final OrganisasiRepository repo;

    public OrganisasiService(OrganisasiRepository repo) {
        this.repo = repo;
    }

    public List<OrganisasiResponse> findPublic(String kategori) {
        Status status = Status.TAMPIL;
        List<Organisasi> list;
        if (kategori == null || kategori.isBlank()) {
            list = repo.findByStatusOrderByUrutanTampilAsc(status);
        } else {
            Kategori kat = Kategori.valueOf(kategori.toUpperCase());
            list = repo.findByStatusAndKategoriOrderByUrutanTampilAsc(status, kat);
        }
        return list.stream().map(OrganisasiMapper::toResponse).collect(Collectors.toList());
    }

    public OrganisasiResponse findPublicById(Long id) {
        Organisasi e = repo.findById(id)
            .filter(o -> o.getStatus() == Status.TAMPIL)
            .orElseThrow(() -> new ResourceNotFoundException("Organisasi tidak ditemukan atau tidak tersedia"));
        return OrganisasiMapper.toResponse(e);
    }

    public List<OrganisasiResponse> adminList(String q, String kategori) {
        List<Organisasi> list;
        if (kategori != null && !kategori.isBlank()) {
            list = repo.findByKategori(Kategori.valueOf(kategori.toUpperCase()));
        } else {
            list = repo.findAll();
        }
        if (q != null && !q.isBlank()) {
            String ql = q.toLowerCase();
            list = list.stream().filter(o ->
                (o.getNama() != null && o.getNama().toLowerCase().contains(ql)) ||
                (o.getKode() != null && o.getKode().toLowerCase().contains(ql)) ||
                (o.getEmail() != null && o.getEmail().toLowerCase().contains(ql)) ||
                (o.getInstagram() != null && o.getInstagram().toLowerCase().contains(ql))
            ).collect(Collectors.toList());
        }
        return list.stream().map(OrganisasiMapper::toResponse).collect(Collectors.toList());
    }

    public OrganisasiResponse adminGet(Long id) {
        Organisasi e = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Organisasi tidak ditemukan"));
        return OrganisasiMapper.toResponse(e);
    }

    public OrganisasiResponse adminCreate(OrganisasiRequest req) {
        if (repo.existsByKode(req.getKode())) {
            throw new IllegalArgumentException("Kode organisasi sudah digunakan: " + req.getKode());
        }
        Organisasi e = OrganisasiMapper.toEntity(req);
        e = repo.save(e);
        return OrganisasiMapper.toResponse(e);
    }

    public OrganisasiResponse adminUpdate(Long id, OrganisasiRequest req) {
        Organisasi e = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Organisasi tidak ditemukan"));
        if (!e.getKode().equals(req.getKode()) && repo.existsByKodeAndIdNot(req.getKode(), id)) {
            throw new IllegalArgumentException("Kode organisasi sudah digunakan: " + req.getKode());
        }
        OrganisasiMapper.copyToEntity(req, e);
        // Bangun ulang pengurus & kegiatan; fotoGaleri dikelola lewat endpoint upload/hapus terpisah.
        e.getPengurus().clear();
        if (req.getPengurus() != null) {
            req.getPengurus().forEach(p -> {
                ac.id.polinema.organisasi_backend.entity.Pengurus x = new ac.id.polinema.organisasi_backend.entity.Pengurus();
                x.setNama(p.getNama());
                x.setJabatan(p.getJabatan());
                x.setOrganisasi(e);
                e.getPengurus().add(x);
            });
        }
        e.getKegiatan().clear();
        if (req.getKegiatan() != null) {
            req.getKegiatan().forEach(k -> {
                ac.id.polinema.organisasi_backend.entity.Kegiatan x = new ac.id.polinema.organisasi_backend.entity.Kegiatan();
                x.setJudul(k.getJudul());
                x.setTanggal(k.getTanggal());
                x.setOrganisasi(e);
                e.getKegiatan().add(x);
            });
        }
        Organisasi saved = repo.save(e);
        return OrganisasiMapper.toResponse(saved);
    }

    public void adminDelete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Organisasi tidak ditemukan");
        }
        repo.deleteById(id);
    }

    public RingkasanDto ringkasan() {
        long total = repo.count();
        long ditampilkan = repo.countByStatus(Status.TAMPIL);
        long draf = repo.countByStatus(Status.DRAF);
        RingkasanDto r = new RingkasanDto();
        r.setTotal(total);
        r.setDitampilkan(ditampilkan);
        r.setDraf(draf);
        return r;
    }

    public void setLogo(Long id, String path) {
        Organisasi e = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Organisasi tidak ditemukan"));
        e.setLogo(path);
        repo.save(e);
    }

    public void setStrukturOrganisasi(Long id, String path) {
        Organisasi e = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Organisasi tidak ditemukan"));
        e.setStrukturOrganisasi(path);
        repo.save(e);
    }

    public void addGaleri(Long id, String path) {
        Organisasi e = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Organisasi tidak ditemukan"));
        ac.id.polinema.organisasi_backend.entity.FotoGaleri g = new ac.id.polinema.organisasi_backend.entity.FotoGaleri();
        g.setPath(path);
        g.setOrganisasi(e);
        e.getFotoGaleri().add(g);
        repo.save(e);
    }

    public void deleteGaleri(Long organisasiId, Long galeriId) {
        Organisasi e = repo.findById(organisasiId)
            .orElseThrow(() -> new ResourceNotFoundException("Organisasi tidak ditemukan"));
        boolean removed = e.getFotoGaleri().removeIf(g -> g.getId().equals(galeriId));
        if (!removed) {
            throw new ResourceNotFoundException("Foto galeri tidak ditemukan");
        }
        repo.save(e);
    }
}
