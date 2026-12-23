package ac.id.polinema.organisasi_backend.controller;

import ac.id.polinema.organisasi_backend.dto.OrganisasiRequest;
import ac.id.polinema.organisasi_backend.dto.OrganisasiResponse;
import ac.id.polinema.organisasi_backend.dto.RingkasanDto;
import ac.id.polinema.organisasi_backend.service.OrganisasiService;
import ac.id.polinema.organisasi_backend.storage.FileStorageService;
import jakarta.validation.Valid;
import java.util.List;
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
@RequestMapping("/api/admin/organisasi")
public class OrganisasiAdminController {

    private final OrganisasiService service;
    private final FileStorageService storage;

    public OrganisasiAdminController(OrganisasiService service, FileStorageService storage) {
        this.service = service;
        this.storage = storage;
    }

    @GetMapping
    public ResponseEntity<List<OrganisasiResponse>> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String kategori) {
        return ResponseEntity.ok(service.adminList(q, kategori));
    }

    @GetMapping("/ringkasan")
    public ResponseEntity<RingkasanDto> ringkasan() {
        return ResponseEntity.ok(service.ringkasan());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrganisasiResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.adminGet(id));
    }

    @PostMapping
    public ResponseEntity<OrganisasiResponse> create(@Valid @RequestBody OrganisasiRequest req) {
        return ResponseEntity.ok(service.adminCreate(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrganisasiResponse> update(@PathVariable Long id, @Valid @RequestBody OrganisasiRequest req) {
        return ResponseEntity.ok(service.adminUpdate(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.adminDelete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/logo")
    public ResponseEntity<OrganisasiResponse> uploadLogo(@PathVariable Long id,
            @RequestParam MultipartFile file) {
        String path = storage.storeImage(file);
        service.setLogo(id, path);
        return ResponseEntity.ok(service.adminGet(id));
    }

    @PostMapping("/{id}/struktur")
    public ResponseEntity<OrganisasiResponse> uploadStruktur(@PathVariable Long id,
            @RequestParam MultipartFile file) {
        String path = storage.storeImage(file);
        service.setStrukturOrganisasi(id, path);
        return ResponseEntity.ok(service.adminGet(id));
    }

    @PostMapping("/{id}/galeri")
    public ResponseEntity<OrganisasiResponse> uploadGaleri(@PathVariable Long id,
            @RequestParam MultipartFile file) {
        String path = storage.storeImage(file);
        service.addGaleri(id, path);
        return ResponseEntity.ok(service.adminGet(id));
    }

    @DeleteMapping("/{id}/galeri/{galeriId}")
    public ResponseEntity<Void> deleteGaleri(@PathVariable Long id, @PathVariable Long galeriId) {
        service.deleteGaleri(id, galeriId);
        return ResponseEntity.noContent().build();
    }
}
