package ac.id.polinema.organisasi_backend.controller;

import ac.id.polinema.organisasi_backend.dto.InformasiRequest;
import ac.id.polinema.organisasi_backend.dto.InformasiResponse;
import ac.id.polinema.organisasi_backend.service.InformasiService;
import ac.id.polinema.organisasi_backend.storage.FileStorageService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/admin/informasi")
public class InformasiAdminController {

    private final InformasiService service;
    private final FileStorageService storage;

    public InformasiAdminController(InformasiService service, FileStorageService storage) {
        this.service = service;
        this.storage = storage;
    }

    @GetMapping
    public ResponseEntity<List<InformasiResponse>> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String kategori,
            @RequestParam(required = false) String jenis,
            @RequestParam(required = false) String status) {
        return ResponseEntity.ok(service.adminList(q, kategori, jenis, status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InformasiResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.adminGet(id));
    }

    @PostMapping
    public ResponseEntity<InformasiResponse> create(@Valid @RequestBody InformasiRequest req) {
        return ResponseEntity.ok(service.adminCreate(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InformasiResponse> update(@PathVariable Long id, @Valid @RequestBody InformasiRequest req) {
        return ResponseEntity.ok(service.adminUpdate(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.adminDelete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/upload")
    public ResponseEntity<Map<String, String>> upload(@RequestParam MultipartFile file) {
        String stored = storage.storeImage(file);
        return ResponseEntity.ok(Map.of("url", "/uploads/" + stored));
    }
}
