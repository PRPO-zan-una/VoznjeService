package si.prodriver.services;

import si.prodriver.persistence.VoznjaPodatki;
import si.prodriver.persistence.VoznjeRepozitorij;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
/**
 * Poslovna logika za upravljanje voženj.
 */
@ApplicationScoped
public class VoznjeStoritev {

    @Inject
    VoznjeRepozitorij voznjeRepozitorij;

    /**
     * Shrani novo vožnjo.
     */
    public VoznjaZapis ustvariVoznjo(
            UUID uporabnikId,
            UUID avtoId,
            Long prevozenaRazdalja,
            Double povprecnaHitrost,
            Double povprecnaPoraba,
            java.time.OffsetDateTime zacetekVoznje,
            java.time.OffsetDateTime konecVoznje) {

        preveriPodatkeVoznje(
            prevozenaRazdalja,
            povprecnaHitrost,
            povprecnaPoraba,
            zacetekVoznje,
            konecVoznje
        );

        VoznjaPodatki podatki = new VoznjaPodatki();

        podatki.setId(UUID.randomUUID());
        podatki.setUporabnikId(uporabnikId);
        podatki.setAvtoId(avtoId);
        podatki.setPrevozenaRazdalja(prevozenaRazdalja);
        podatki.setPovprecnaHitrost(povprecnaHitrost);
        podatki.setPovprecnaPoraba(povprecnaPoraba);
        podatki.setZacetekVoznje(zacetekVoznje);
        podatki.setKonecVoznje(konecVoznje);

        long trajanje = Duration.between(
                zacetekVoznje,
                konecVoznje
        ).getSeconds();

        podatki.setTrajanjeVoznje(trajanje);

        voznjeRepozitorij.shrani(podatki);

        return pretvoriVZapis(podatki);
    }

    /**
     * Poišče vožnjo po ID-ju in preveri, ali pripada uporabniku in avtomobilu.
     */
    public VoznjaZapis najdiPoId(
            UUID uporabnikId,
            UUID avtoId,
            UUID voznjaId) {

        VoznjaPodatki podatki = voznjeRepozitorij.najdiPoId(voznjaId)
                .orElseThrow(() -> new VoznjaNeObstajaException(
                        "Vožnja ne obstaja."
                ));

        preveriLastnistvo(podatki, uporabnikId, avtoId);

        return pretvoriVZapis(podatki);
    }

    /**
     * Vrne vse vožnje določenega avtomobila uporabnika.
     */
    public List<VoznjaZapis> najdiVse(UUID uporabnikId, UUID avtoId) {

        return voznjeRepozitorij.najdiVseZaAvto(avtoId)
                .stream()
                .filter(voznja -> voznja.getUporabnikId().equals(uporabnikId))
                .map(this::pretvoriVZapis)
                .toList();
    }

    /**
     * Preveri, ali vožnja pripada podanemu uporabniku in avtomobilu.
     */
    private void preveriLastnistvo(
            VoznjaPodatki voznja,
            UUID uporabnikId,
            UUID avtoId) {

        if (!voznja.getUporabnikId().equals(uporabnikId)
                || !voznja.getAvtoId().equals(avtoId)) {

            throw new VoznjaNeObstajaException(
                    "Vožnja ne obstaja."
            );
        }
    }

    /**
     * Pretvori podatke iz persistence modula v notranji zapis.
     */
    private VoznjaZapis pretvoriVZapis(VoznjaPodatki podatki) {

        VoznjaZapis zapis = new VoznjaZapis();

        zapis.setId(podatki.getId());
        zapis.setUporabnikId(podatki.getUporabnikId());
        zapis.setAvtoId(podatki.getAvtoId());
        zapis.setPrevozenaRazdalja(podatki.getPrevozenaRazdalja());
        zapis.setPovprecnaHitrost(podatki.getPovprecnaHitrost());
        zapis.setPovprecnaPoraba(podatki.getPovprecnaPoraba());
        zapis.setZacetekVoznje(podatki.getZacetekVoznje());
        zapis.setKonecVoznje(podatki.getKonecVoznje());
        zapis.setTrajanjeVoznje(podatki.getTrajanjeVoznje());

        return zapis;
    }

    /**
     * Preveri pravilnost podatkov nove vožnje.
     */
    private void preveriPodatkeVoznje(
            Long prevozenaRazdalja,
            Double povprecnaHitrost,
            Double povprecnaPoraba,
            java.time.OffsetDateTime zacetekVoznje,
            java.time.OffsetDateTime konecVoznje) {

        if (prevozenaRazdalja == null || prevozenaRazdalja <= 0) {
            throw new NeveljavnaVoznjaException(
                    "Prevožena razdalja mora biti večja od 0."
            );
        }

        if (povprecnaHitrost == null
                || !Double.isFinite(povprecnaHitrost)
                || povprecnaHitrost <= 0) {

            throw new NeveljavnaVoznjaException(
                    "Povprečna hitrost mora biti večja od 0."
            );
        }

        if (povprecnaPoraba == null
                || !Double.isFinite(povprecnaPoraba)
                || povprecnaPoraba < 0) {

            throw new NeveljavnaVoznjaException(
                    "Povprečna poraba ne sme biti negativna."
            );
        }

        if (zacetekVoznje == null || konecVoznje == null) {
            throw new NeveljavnaVoznjaException(
                    "Začetek in konec vožnje morata biti podana."
            );
        }

        if (!konecVoznje.isAfter(zacetekVoznje)) {
            throw new NeveljavnaVoznjaException(
                    "Konec vožnje mora biti pozneje od začetka."
            );
        }

        long trajanje = java.time.Duration.between(
                zacetekVoznje,
                konecVoznje
        ).getSeconds();

        if (trajanje <= 0) {
            throw new NeveljavnaVoznjaException(
                    "Trajanje vožnje mora biti vsaj 1 sekundo."
            );
        }
    }

    /**
     * Izračuna statistiko voženj za izbrano obdobje.
     * Začetni in končni datum sta vključena v obdobje.
     */
    public VoznjeStatistikaZapis izracunajStatistiko(
            UUID uporabnikId,
            UUID avtoId,
            LocalDate od,
            LocalDate doDatuma) {

        if (od == null || doDatuma == null) {
            throw new NeveljavnaVoznjaException(
                    "Začetni in končni datum morata biti podana."
            );
        }

        if (doDatuma.isBefore(od)) {
            throw new NeveljavnaVoznjaException(
                    "Končni datum ne sme biti pred začetnim datumom."
            );
        }

        List<VoznjaZapis> voznje = najdiVse(uporabnikId, avtoId)
                .stream()
                .filter(voznja -> {
                    LocalDate datumVoznje =
                            voznja.getZacetekVoznje().toLocalDate();

                    return !datumVoznje.isBefore(od)
                            && !datumVoznje.isAfter(doDatuma);
                })
                .toList();

        long skupnaRazdalja = voznje.stream()
                .mapToLong(VoznjaZapis::getPrevozenaRazdalja)
                .sum();

        long skupniCasVoznje = voznje.stream()
                .mapToLong(VoznjaZapis::getTrajanjeVoznje)
                .sum();

        double povprecnaHitrost = 0.0;

        if (skupniCasVoznje > 0) {
            povprecnaHitrost =
                    (skupnaRazdalja / 1000.0)
                            / (skupniCasVoznje / 3600.0);
        }

        double skupnaPorabaGoriva = voznje.stream()
                .mapToDouble(voznja ->
                        (voznja.getPrevozenaRazdalja() / 1000.0)
                                * voznja.getPovprecnaPoraba() / 100.0)
                .sum();

        double povprecnaPoraba = 0.0;

        if (skupnaRazdalja > 0) {
            povprecnaPoraba =
                    skupnaPorabaGoriva
                            / (skupnaRazdalja / 1000.0)
                            * 100.0;
        }

        VoznjeStatistikaZapis statistika = new VoznjeStatistikaZapis();

        statistika.setSteviloVoznj(voznje.size());
        statistika.setSkupnaRazdalja(skupnaRazdalja);
        statistika.setSkupniCasVoznje(skupniCasVoznje);
        statistika.setPovprecnaHitrost(povprecnaHitrost);
        statistika.setPovprecnaPoraba(povprecnaPoraba);
        statistika.setSkupnaPorabaGoriva(skupnaPorabaGoriva);

        statistika.setVoznje(voznje);

        return statistika;
    }

    /**
    * Izračuna skupno prevoženo razdaljo v izbranem obdobju.
    * Če končni datum ni podan, uporabi trenutni datum.
    */
    public Long izracunajPrevozenaRazdalja(
            UUID uporabnikId,
            UUID avtoId,
            LocalDate od,
            LocalDate doDatuma) {

        if (od == null) {
            throw new NeveljavnaVoznjaException(
                    "Začetni datum mora biti podan."
            );
        }

        LocalDate koncniDatum =
                doDatuma == null ? LocalDate.now() : doDatuma;

        if (koncniDatum.isBefore(od)) {
            throw new NeveljavnaVoznjaException(
                    "Končni datum ne sme biti pred začetnim datumom."
            );
        }

        return najdiVse(uporabnikId, avtoId)
                .stream()
                .filter(voznja -> {
                    LocalDate datumVoznje =
                            voznja.getZacetekVoznje().toLocalDate();

                    return !datumVoznje.isBefore(od)
                            && !datumVoznje.isAfter(koncniDatum);
                })
                .mapToLong(VoznjaZapis::getPrevozenaRazdalja)
                .sum();
    }
}
