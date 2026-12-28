
package si.prodriver.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import si.prodriver.persistence.entity.Voznja;

@ApplicationScoped
public class VoznjeRepozitorij implements PanacheRepositoryBase<Voznja, UUID> {

    @Transactional
    public Voznja shrani(Voznja voznja) {
        persist(voznja);
        return voznja;
    }

    public Optional<Voznja> najdiPoId(UUID voznjaId) {
        return findByIdOptional(voznjaId);
    }

    public List<Voznja> najdiVseZaAvto(UUID avtoId) {
        return find("avtoId", avtoId).list();
    }
}
