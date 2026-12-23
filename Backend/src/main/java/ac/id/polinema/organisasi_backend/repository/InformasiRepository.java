package ac.id.polinema.organisasi_backend.repository;

import ac.id.polinema.organisasi_backend.entity.Informasi;
import ac.id.polinema.organisasi_backend.entity.JenisInformasi;
import ac.id.polinema.organisasi_backend.entity.StatusInformasi;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InformasiRepository extends JpaRepository<Informasi, Long> {

    List<Informasi> findByStatusOrderByTanggalDescIdDesc(StatusInformasi status);

    List<Informasi> findByJenisAndStatusOrderByTanggalDescIdDesc(JenisInformasi jenis, StatusInformasi status);

    List<Informasi> findAllByOrderByTanggalDescIdDesc();

    Optional<Informasi> findBySlugAndStatus(String slug, StatusInformasi status);

    Optional<Informasi> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, Long id);
}
