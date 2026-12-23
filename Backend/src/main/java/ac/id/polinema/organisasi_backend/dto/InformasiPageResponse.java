package ac.id.polinema.organisasi_backend.dto;

import java.util.List;

public record InformasiPageResponse(
        List<InformasiResponse> content,
        int page,
        int size,
        long totalElements,
        int totalPages) {
}
