package si.prodriver.api;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import si.prodriver.api.model.Voznja;
import si.prodriver.api.model.VoznjaInput;
import si.prodriver.api.model.VoznjeStatistika;
import si.prodriver.services.VoznjaZapis;
import si.prodriver.services.VoznjeStatistikaZapis;
import si.prodriver.services.VoznjeStoritev;

import java.util.List;

/**
 * REST vir za upravljanje voženj.
 * Povezuje REST API s poslovno logiko.
 */
@ApplicationScoped
public class VoznjeVir implements VoznjeApi {

    private final VoznjeStoritev voznjeStoritev;

        @Inject
        public VoznjeVir(VoznjeStoritev voznjeStoritev) {
                this.voznjeStoritev = voznjeStoritev;
        }

    /**
     * Vrne statistiko voženj za izbrano obdobje.
     */
    @Override
    public VoznjeStatistika getVoznjeStatistika(
            UUID uporabnikId,
            UUID avtoId,
            LocalDate od,
            LocalDate _do) {

        VoznjeStatistikaZapis zapis =
                voznjeStoritev.izracunajStatistiko(
                        uporabnikId,
                        avtoId,
                        od,
                        _do
                );

        VoznjeStatistika statistika = new VoznjeStatistika();

        statistika.setSteviloVoznj(zapis.getSteviloVoznj());
        statistika.setSkupnaRazdalja(zapis.getSkupnaRazdalja());
        statistika.setSkupniCasVoznje(zapis.getSkupniCasVoznje());
        statistika.setPovprecnaHitrost(zapis.getPovprecnaHitrost());
        statistika.setPovprecnaPoraba(zapis.getPovprecnaPoraba());
        statistika.setSkupnaPorabaGoriva(zapis.getSkupnaPorabaGoriva());

        statistika.setVoznje(
                zapis.getVoznje().stream()
                        .map(this::pretvoriVApiModel)
                        .toList()
        );

        return statistika;
    }

    /**
     * Shrani novo vožnjo.
     */
    @Override
    public Voznja createVoznja(
            UUID uporabnikId,
            UUID avtoId,
            @Valid @NotNull VoznjaInput voznjaInput) {

        VoznjaZapis zapis = voznjeStoritev.ustvariVoznjo(
                uporabnikId,
                avtoId,
                voznjaInput.getPrevozenaRazdalja(),
                voznjaInput.getPovprecnaHitrost(),
                voznjaInput.getPovprecnaPoraba(),
                voznjaInput.getZacetekVoznje(),
                voznjaInput.getKonecVoznje()
        );

        return pretvoriVApiModel(zapis);
    }

    /**
     * Vrne skupno prevoženo razdaljo v izbranem obdobju.
     */
    @Override
    public Long getPrevozenaRazdalja(
            UUID uporabnikId,
            UUID avtoId,
            @NotNull LocalDate od,
            LocalDate _do) {

        return voznjeStoritev.izracunajPrevozenaRazdalja(
                uporabnikId,
                avtoId,
                od,
                _do
        );
    }

    /**
     * Vrne posamezno vožnjo.
     */
    @Override
    public Voznja getVoznja(
            UUID uporabnikId,
            UUID avtoId,
            UUID voznjaId) {

        VoznjaZapis zapis = voznjeStoritev.najdiPoId(
                uporabnikId,
                avtoId,
                voznjaId
        );

        return pretvoriVApiModel(zapis);
    }

    /**
     * Pretvori notranji zapis vožnje v API-model.
     */
    private Voznja pretvoriVApiModel(VoznjaZapis zapis) {

        Voznja voznja = new Voznja();

        voznja.setId(zapis.getId());
        voznja.setUporabnikId(zapis.getUporabnikId());
        voznja.setAvtoId(zapis.getAvtoId());
        voznja.setPrevozenaRazdalja(zapis.getPrevozenaRazdalja());
        voznja.setPovprecnaHitrost(zapis.getPovprecnaHitrost());
        voznja.setPovprecnaPoraba(zapis.getPovprecnaPoraba());
        voznja.setZacetekVoznje(zapis.getZacetekVoznje());
        voznja.setKonecVoznje(zapis.getKonecVoznje());
        voznja.setTrajanjeVoznje(zapis.getTrajanjeVoznje());

        return voznja;
    }
}
