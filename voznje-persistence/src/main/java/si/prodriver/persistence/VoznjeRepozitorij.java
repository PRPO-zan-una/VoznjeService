package si.prodriver.persistence;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Začasni repozitorij za shranjevanje voženj v pomnilnik.
 */
@ApplicationScoped
public class VoznjeRepozitorij {

    private final ConcurrentHashMap<UUID, VoznjaPodatki> voznje =
            new ConcurrentHashMap<>();

    /**
     * Shrani novo vožnjo.
     */
    public VoznjaPodatki shrani(VoznjaPodatki voznja) {
        voznje.put(voznja.getId(), voznja);
        return voznja;
    }

    /**
     * Poišče vožnjo po njenem ID-ju.
     */
    public Optional<VoznjaPodatki> najdiPoId(UUID voznjaId) {
        return Optional.ofNullable(voznje.get(voznjaId));
    }

    /**
     * Vrne vse vožnje določenega avtomobila.
     */
    public List<VoznjaPodatki> najdiVseZaAvto(UUID avtoId) {
        return voznje.values()
                .stream()
                .filter(voznja -> voznja.getAvtoId().equals(avtoId))
                .toList();
    }
}
