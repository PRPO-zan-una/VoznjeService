
package si.prodriver.persistence.entity;

import java.time.OffsetDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

@Entity
@Table(name = "voznja")
public class Voznja extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(name = "uporabnik_id", nullable = false)
    public UUID uporabnikId;

    @Column(name = "avto_id", nullable = false)
    public UUID avtoId;

    @Column(name = "prevozena_razdalja", nullable = false)
    public Long prevozenaRazdalja;

    @Column(name = "povprecna_hitrost", nullable = false)
    public Double povprecnaHitrost;

    @Column(name = "povprecna_poraba", nullable = false)
    public Double povprecnaPoraba;

    @Column(name = "zacetek_voznje", nullable = false)
    public OffsetDateTime zacetekVoznje;

    @Column(name = "konec_voznje", nullable = false)
    public OffsetDateTime konecVoznje;

    @Column(name = "trajanje_voznje", nullable = false)
    public Long trajanjeVoznje;
}
