package si.prodriver.persistence;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Podatki o posamezni vožnji, ki se shranjujejo v persistence modulu.
 */
public class VoznjaPodatki {

    private UUID id;
    private UUID uporabnikId;
    private UUID avtoId;

    private Long prevozenaRazdalja;
    private Double povprecnaHitrost;
    private Double povprecnaPoraba;

    private OffsetDateTime zacetekVoznje;
    private OffsetDateTime konecVoznje;

    private Long trajanjeVoznje;

    public VoznjaPodatki() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getUporabnikId() {
        return uporabnikId;
    }

    public void setUporabnikId(UUID uporabnikId) {
        this.uporabnikId = uporabnikId;
    }

    public UUID getAvtoId() {
        return avtoId;
    }

    public void setAvtoId(UUID avtoId) {
        this.avtoId = avtoId;
    }

    public Long getPrevozenaRazdalja() {
        return prevozenaRazdalja;
    }

    public void setPrevozenaRazdalja(Long prevozenaRazdalja) {
        this.prevozenaRazdalja = prevozenaRazdalja;
    }

    public Double getPovprecnaHitrost() {
        return povprecnaHitrost;
    }

    public void setPovprecnaHitrost(Double povprecnaHitrost) {
        this.povprecnaHitrost = povprecnaHitrost;
    }

    public Double getPovprecnaPoraba() {
        return povprecnaPoraba;
    }

    public void setPovprecnaPoraba(Double povprecnaPoraba) {
        this.povprecnaPoraba = povprecnaPoraba;
    }

    public OffsetDateTime getZacetekVoznje() {
        return zacetekVoznje;
    }

    public void setZacetekVoznje(OffsetDateTime zacetekVoznje) {
        this.zacetekVoznje = zacetekVoznje;
    }

    public OffsetDateTime getKonecVoznje() {
        return konecVoznje;
    }

    public void setKonecVoznje(OffsetDateTime konecVoznje) {
        this.konecVoznje = konecVoznje;
    }

    public Long getTrajanjeVoznje() {
        return trajanjeVoznje;
    }

    public void setTrajanjeVoznje(Long trajanjeVoznje) {
        this.trajanjeVoznje = trajanjeVoznje;
    }
}
