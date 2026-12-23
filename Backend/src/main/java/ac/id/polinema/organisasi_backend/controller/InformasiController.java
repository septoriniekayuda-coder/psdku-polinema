package ac.id.polinema.organisasi_backend.controller;

import ac.id.polinema.organisasi_backend.dto.InformasiPageResponse;
import ac.id.polinema.organisasi_backend.dto.InformasiResponse;
import ac.id.polinema.organisasi_backend.entity.JenisInformasi;
import ac.id.polinema.organisasi_backend.service.InformasiService;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class InformasiController {

    private final InformasiService service;

    public InformasiController(InformasiService service) {
        this.service = service;
    }

    @GetMapping("/informasi")
    public ResponseEntity<InformasiPageResponse> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String kategori,
            @RequestParam(required = false) String jenis,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "6") int size) {
        return ResponseEntity.ok(service.publicList(q, kategori, jenis, page, size));
    }

    @GetMapping("/informasi/slug/{slug}")
    public ResponseEntity<InformasiResponse> detail(@PathVariable String slug) {
        return ResponseEntity.ok(service.publicBySlug(slug));
    }

    @PostMapping("/informasi/{id}/view")
    public ResponseEntity<Map<String, Object>> view(@PathVariable Long id) {
        return ResponseEntity.ok(service.incrementView(id));
    }

    @GetMapping("/berita")
    public ResponseEntity<List<Map<String, Object>>> berita() {
        return ResponseEntity.ok(service.legacyList(JenisInformasi.BERITA));
    }

    @GetMapping("/pengumuman")
    public ResponseEntity<List<Map<String, Object>>> pengumuman() {
        return ResponseEntity.ok(service.legacyList(JenisInformasi.PENGUMUMAN));
    }
}
