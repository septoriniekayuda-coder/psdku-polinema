package ac.id.polinema.organisasi_backend.controller;

import ac.id.polinema.organisasi_backend.dto.OrganisasiRequest;
import ac.id.polinema.organisasi_backend.dto.OrganisasiResponse;
import ac.id.polinema.organisasi_backend.service.OrganisasiService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/organisasi")
public class OrganisasiController {

    private final OrganisasiService service;

    public OrganisasiController(OrganisasiService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<OrganisasiResponse>> list(
            @RequestParam(required = false) String kategori) throws BindException {
        return ResponseEntity.ok(service.findPublic(kategori));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrganisasiResponse> getById(@org.springframework.web.bind.annotation.PathVariable Long id) {
        return ResponseEntity.ok(service.findPublicById(id));
    }
}
