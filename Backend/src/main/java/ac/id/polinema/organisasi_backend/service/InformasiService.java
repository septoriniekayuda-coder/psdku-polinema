package ac.id.polinema.organisasi_backend.service;

import ac.id.polinema.organisasi_backend.dto.InformasiPageResponse;
import ac.id.polinema.organisasi_backend.dto.InformasiRequest;
import ac.id.polinema.organisasi_backend.dto.InformasiResponse;
import ac.id.polinema.organisasi_backend.entity.Informasi;
import ac.id.polinema.organisasi_backend.entity.JenisInformasi;
import ac.id.polinema.organisasi_backend.entity.KategoriInformasi;
import ac.id.polinema.organisasi_backend.entity.StatusInformasi;
import ac.id.polinema.organisasi_backend.exception.ResourceNotFoundException;
import ac.id.polinema.organisasi_backend.repository.InformasiRepository;
import java.text.Normalizer;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InformasiService {

    private final InformasiRepository repo;

    public InformasiService(InformasiRepository repo) {
        this.repo = repo;
    }

    public InformasiPageResponse publicList(String q, String kategori, String jenis, int page, int size) {
        List<Informasi> list = repo.findByStatusOrderByTanggalDescIdDesc(StatusInformasi.TAMPIL);
        if (kategori != null && !kategori.isBlank()) {
            KategoriInformasi kat = parseKategori(kategori);
            list = list.stream().filter(i -> i.getKategori() == kat).collect(Collectors.toList());
        }
        if (jenis != null && !jenis.isBlank()) {
            JenisInformasi j = parseJenis(jenis);
            list = list.stream().filter(i -> i.getJenis() == j).collect(Collectors.toList());
        }
        if (q != null && !q.isBlank()) {
            String key = q.toLowerCase(Locale.ROOT).trim();
            list = list.stream().filter(i ->
                contains(i.getJudul(), key) || contains(stripHtml(i.getRingkasan()), key)
                    || contains(stripHtml(i.getKonten()), key)
            ).collect(Collectors.toList());
        }
        long total = list.size();
        int safeSize = Math.max(1, Math.min(size, 50));
        int safePage = Math.max(0, page);
        int totalPages = (int) Math.ceil((double) total / safeSize);
        int from = Math.min(safePage * safeSize, list.size());
        int to = Math.min(from + safeSize, list.size());
        List<InformasiResponse> content = list.subList(from, to).stream()
            .map(this::toResponse).collect(Collectors.toList());
        return new InformasiPageResponse(content, safePage, safeSize, total, totalPages);
    }

    public InformasiResponse publicBySlug(String slug) {
        Informasi e = repo.findBySlugAndStatus(slug, StatusInformasi.TAMPIL)
            .orElseThrow(() -> new ResourceNotFoundException("Informasi tidak ditemukan atau tidak tersedia"));
        return toResponse(e);
    }

    public Map<String, Object> incrementView(Long id) {
        Informasi e = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Informasi tidak ditemukan"));
        e.setView((e.getView() == null ? 0 : e.getView()) + 1);
        repo.save(e);
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("view", e.getView());
        return res;
    }

    public List<InformasiResponse> adminList(String q, String kategori, String jenis, String status) {
        List<Informasi> list = repo.findAllByOrderByTanggalDescIdDesc();
        if (kategori != null && !kategori.isBlank()) {
            KategoriInformasi kat = parseKategori(kategori);
            list = list.stream().filter(i -> i.getKategori() == kat).collect(Collectors.toList());
        }
        if (jenis != null && !jenis.isBlank()) {
            JenisInformasi j = parseJenis(jenis);
            list = list.stream().filter(i -> i.getJenis() == j).collect(Collectors.toList());
        }
        if (status != null && !status.isBlank()) {
            StatusInformasi st = parseStatus(status);
            list = list.stream().filter(i -> i.getStatus() == st).collect(Collectors.toList());
        }
        if (q != null && !q.isBlank()) {
            String key = q.toLowerCase(Locale.ROOT).trim();
            list = list.stream().filter(i ->
                contains(i.getJudul(), key) || contains(i.getSlug(), key)
                    || contains(i.getKonten(), key)
            ).collect(Collectors.toList());
        }
        return list.stream().map(this::toResponse).collect(Collectors.toList());
    }

    public InformasiResponse adminGet(Long id) {
        return toResponse(find(id));
    }

    public InformasiResponse adminCreate(InformasiRequest req) {
        Informasi e = new Informasi();
        applyRequest(e, req, true);
        String base = req.slug() != null && !req.slug().isBlank() ? slugify(req.slug()) : slugify(req.judul());
        e.setSlug(uniqueSlug(base, null));
        return toResponse(repo.save(e));
    }

    public InformasiResponse adminUpdate(Long id, InformasiRequest req) {
        Informasi e = find(id);
        applyRequest(e, req, false);
        if (req.slug() != null && !req.slug().isBlank()) {
            String wanted = slugify(req.slug());
            if (!wanted.equals(e.getSlug())) {
                e.setSlug(uniqueSlug(wanted, id));
            }
        }
        return toResponse(repo.save(e));
    }

    public void adminDelete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Informasi tidak ditemukan");
        }
        repo.deleteById(id);
    }

    public List<Map<String, Object>> legacyList(JenisInformasi jenis) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Informasi i : repo.findByJenisAndStatusOrderByTanggalDescIdDesc(jenis, StatusInformasi.TAMPIL)) {
            Map<String, Object> m = new LinkedHashMap<>();
            if (jenis == JenisInformasi.BERITA) {
                m.put("id_berita", i.getId());
            } else {
                m.put("id_pengumuman", i.getId());
            }
            m.put("id", i.getId());
            m.put("judul", i.getJudul());
            m.put("slug", i.getSlug());
            m.put("kategori", i.getKategori().name());
            m.put("deskripsi", i.getKonten());
            m.put("ringkasan", i.getRingkasan());
            m.put("tanggal", i.getTanggal());
            m.put("file", i.getGambar());
            m.put("gambar", i.getGambar());
            m.put("view", i.getView());
            m.put("status", i.getStatus().name());
            result.add(m);
        }
        return result;
    }

    private Informasi find(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Informasi tidak ditemukan"));
    }

    private void applyRequest(Informasi e, InformasiRequest req, boolean creating) {
        e.setJenis(req.jenis() == null || req.jenis().isBlank() ? JenisInformasi.BERITA : parseJenis(req.jenis()));
        e.setJudul(req.judul().trim());
        e.setKategori(req.kategori() == null || req.kategori().isBlank()
            ? KategoriInformasi.UMUM : parseKategori(req.kategori()));
        e.setRingkasan(req.ringkasan());
        e.setKonten(req.konten());
        e.setTanggal(req.tanggal() == null ? LocalDate.now() : req.tanggal());
        if (creating || req.gambar() != null) {
            e.setGambar(req.gambar());
        }
        if (creating || req.penyelenggara() != null) {
            e.setPenyelenggara(req.penyelenggara() == null || req.penyelenggara().isBlank()
                ? null : req.penyelenggara().trim());
        }
        e.setBatasPendaftaran(req.batasPendaftaran());
        e.setStatus(req.status() == null || req.status().isBlank()
            ? StatusInformasi.TAMPIL : parseStatus(req.status()));
        if (e.getView() == null) {
            e.setView(0);
        }
    }

    private InformasiResponse toResponse(Informasi e) {
        return new InformasiResponse(
            e.getId(), e.getJenis().name(), e.getJudul(), e.getSlug(), e.getKategori().name(),
            e.getRingkasan(), e.getKonten(), e.getTanggal(), e.getGambar(),
            e.getBatasPendaftaran(), e.getPenyelenggara(), e.getStatus().name(), e.getView());
    }

    private JenisInformasi parseJenis(String v) {
        try {
            return JenisInformasi.valueOf(v.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Jenis informasi tidak valid: " + v);
        }
    }

    private KategoriInformasi parseKategori(String v) {
        try {
            return KategoriInformasi.valueOf(v.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Kategori informasi tidak valid: " + v);
        }
    }

    private StatusInformasi parseStatus(String v) {
        try {
            return StatusInformasi.valueOf(v.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Status informasi tidak valid: " + v);
        }
    }

    private String uniqueSlug(String base, Long excludeId) {
        String root = base == null || base.isBlank() ? "informasi" : base;
        String candidate = root;
        int n = 2;
        while (excludeId == null ? repo.existsBySlug(candidate) : repo.existsBySlugAndIdNot(candidate, excludeId)) {
            candidate = root + "-" + n++;
        }
        return candidate;
    }

    private String slugify(String text) {
        if (text == null) return "informasi";
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        String slug = normalized.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-").replaceAll("^-+|-+$", "");
        return slug.isBlank() ? "informasi" : slug;
    }

    private boolean contains(String value, String key) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(key);
    }

    private String stripHtml(String value) {
        return value == null ? "" : value.replaceAll("<[^>]*>", " ");
    }
}
