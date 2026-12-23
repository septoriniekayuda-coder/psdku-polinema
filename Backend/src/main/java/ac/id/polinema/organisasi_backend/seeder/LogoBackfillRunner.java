package ac.id.polinema.organisasi_backend.seeder;

import ac.id.polinema.organisasi_backend.entity.Organisasi;
import ac.id.polinema.organisasi_backend.repository.OrganisasiRepository;
import java.util.Map;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(2)
@Component
public class LogoBackfillRunner implements CommandLineRunner {

    private static final String DEFAULT_LOGO = "assets/logo/logo_default.png";
    private static final String DEFAULT_STRUKTUR = "assets/bahan/struktur-organisasi.png";
    private static final Map<String, String> LOGO_BY_KODE = Map.ofEntries(
        Map.entry("BEM", "assets/logo/logo_bem.png"),
        Map.entry("HMTI", "assets/logo/logo_hmti.png"),
        Map.entry("HMSI", "assets/logo/logo_hms.png"),
        Map.entry("HMA", "assets/logo/logo_hma.png"),
        Map.entry("UKM-O", "assets/logo/logo_ukm_olahraga.png"),
        Map.entry("UKM-SB", "assets/logo/logo_ukm_seni.png"),
        Map.entry("UKM-K", "assets/logo/logo_ukm_kerohanian.png"),
        Map.entry("UKM-J", "assets/logo/logo_ukm_jurnalistik.png"),
        Map.entry("UKM-R", "assets/logo/logo_ukm_robotik.png")
    );

    private final OrganisasiRepository repo;

    public LogoBackfillRunner(OrganisasiRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        for (Organisasi o : repo.findAll()) {
            boolean changed = false;

            if (isBlank(o.getLogo())) {
                o.setLogo(LOGO_BY_KODE.getOrDefault(o.getKode(), DEFAULT_LOGO));
                changed = true;
            }
            if (isBlank(o.getPenanggungJawab())) {
                o.setPenanggungJawab("Dosen Pembina");
                changed = true;
            }
            if (isBlank(o.getNamaProdi())) {
                o.setNamaProdi("-");
                changed = true;
            }
            if (isBlank(o.getContactPerson())) {
                o.setContactPerson(isBlank(o.getEmail()) ? "-" : o.getEmail());
                changed = true;
            }
            if (isBlank(o.getStrukturOrganisasi())) {
                o.setStrukturOrganisasi(DEFAULT_STRUKTUR);
                changed = true;
            }

            if (changed) {
                repo.save(o);
            }
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
