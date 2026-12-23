package ac.id.polinema.organisasi_backend.repository;

import ac.id.polinema.organisasi_backend.entity.Kategori;
import ac.id.polinema.organisasi_backend.entity.Organisasi;
import ac.id.polinema.organisasi_backend.entity.Status;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganisasiRepository extends JpaRepository<Organisasi, Long> {

    List<Organisasi> findByStatusAndKategoriOrderByUrutanTampilAsc(Status status, Kategori kategori);

    List<Organisasi> findByStatusOrderByUrutanTampilAsc(Status status);

    List<Organisasi> findByKategori(Kategori kategori);

    boolean existsByKode(String kode);

    boolean existsByKodeAndIdNot(String kode, Long id);

    long countByStatus(Status status);
}
