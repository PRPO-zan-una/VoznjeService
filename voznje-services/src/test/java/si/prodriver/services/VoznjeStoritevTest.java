package si.prodriver.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.OffsetDateTime;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import si.prodriver.persistence.entity.Voznja;
import si.prodriver.persistence.repository.VoznjeRepozitorij;


@ExtendWith(MockitoExtension.class)
class VoznjeStoritevTest {

    @Mock
    VoznjeRepozitorij voznjeRepozitorij;

    @InjectMocks
    VoznjeStoritev voznjeStoritev;

    private UUID uporabnikId;
    private UUID avtoId;
    private OffsetDateTime zacetek;
    private OffsetDateTime konec;

    @BeforeEach
    void nastaviPodatke() {
        uporabnikId = UUID.randomUUID();
        avtoId = UUID.randomUUID();
        zacetek = OffsetDateTime.parse("2026-01-10T10:00:00Z");
        konec = zacetek.plusHours(1);
    }

    @Test
    void ustvariVoznjoShraniPodatkeInIzracunaTrajanje() {
        when(voznjeRepozitorij.shrani(any(Voznja.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        VoznjaZapis rezultat = voznjeStoritev.ustvariVoznjo(
                uporabnikId, avtoId, 100_000L, 80.0, 7.5, zacetek, konec);

        assertNotNull(rezultat);
        assertEquals(uporabnikId, rezultat.getUporabnikId());
        assertEquals(avtoId, rezultat.getAvtoId());
        assertEquals(100_000L, rezultat.getPrevozenaRazdalja());
        assertEquals(80.0, rezultat.getPovprecnaHitrost());
        assertEquals(7.5, rezultat.getPovprecnaPoraba());
        assertEquals(zacetek, rezultat.getZacetekVoznje());
        assertEquals(konec, rezultat.getKonecVoznje());
        assertEquals(3_600L, rezultat.getTrajanjeVoznje());

        verify(voznjeRepozitorij, times(1)).shrani(any(Voznja.class));
    }

    @Test
    void ustvariVoznjoSprejmeNicelnoPorabo() {
        when(voznjeRepozitorij.shrani(any(Voznja.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        VoznjaZapis rezultat = voznjeStoritev.ustvariVoznjo(
                uporabnikId, avtoId, 1_000L, 30.0, 0.0, zacetek, konec);

        assertEquals(0.0, rezultat.getPovprecnaPoraba());
        verify(voznjeRepozitorij).shrani(any(Voznja.class));
    }

    @Test
    void ustvariVoznjoZavrneNicelnoRazdaljo() {
        assertThrows(NeveljavnaVoznjaException.class, () ->
                voznjeStoritev.ustvariVoznjo(
                        uporabnikId, avtoId, 0L, 50.0, 5.0, zacetek, konec));

        verifyNoInteractions(voznjeRepozitorij);
    }

    @Test
    void ustvariVoznjoZavrneManjkajocoRazdaljo() {
        assertThrows(NeveljavnaVoznjaException.class, () ->
                voznjeStoritev.ustvariVoznjo(
                        uporabnikId, avtoId, null, 50.0, 5.0, zacetek, konec));

        verifyNoInteractions(voznjeRepozitorij);
    }

    @Test
    void ustvariVoznjoZavrneNeveljavnoHitrost() {
        assertAll(
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, 0.0, 5.0, zacetek, konec)),
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, -1.0, 5.0, zacetek, konec)),
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, Double.NaN, 5.0, zacetek, konec))
        );

        verifyNoInteractions(voznjeRepozitorij);
    }

    @Test
    void ustvariVoznjoZavrneNeveljavnoPorabo() {
        assertAll(
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, 50.0, null, zacetek, konec)),
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, 50.0, -0.1, zacetek, konec)),
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, 50.0, Double.POSITIVE_INFINITY, zacetek, konec))
        );

        verifyNoInteractions(voznjeRepozitorij);
    }

    @Test
    void ustvariVoznjoZavrneManjkajocZacetekAliKonec() {
        assertAll(
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, 50.0, 5.0, null, konec)),
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, 50.0, 5.0, zacetek, null))
        );

        verifyNoInteractions(voznjeRepozitorij);
    }

    @Test
    void ustvariVoznjoZavrneKonecPredZacetkomAliEnakZacetku() {
        assertAll(
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, 50.0, 5.0,
                                zacetek, zacetek.minusSeconds(1))),
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.ustvariVoznjo(
                                uporabnikId, avtoId, 1_000L, 50.0, 5.0,
                                zacetek, zacetek))
        );

        verifyNoInteractions(voznjeRepozitorij);
    }

    @Test
    void najdiPoIdVrneVoznjoCeObstajaInPripadaUporabniku() {
        UUID voznjaId = UUID.randomUUID();
        Voznja voznja = ustvariEntiteto(
                voznjaId, uporabnikId, avtoId, 12_000L, 60.0, 6.0,
                zacetek, konec, 3_600L);

        when(voznjeRepozitorij.najdiPoId(voznjaId)).thenReturn(Optional.of(voznja));

        VoznjaZapis rezultat = voznjeStoritev.najdiPoId(uporabnikId, avtoId, voznjaId);

        assertEquals(voznjaId, rezultat.getId());
        assertEquals(12_000L, rezultat.getPrevozenaRazdalja());
        assertEquals(3_600L, rezultat.getTrajanjeVoznje());
    }

    @Test
    void najdiPoIdVrzeIzjemoCeVoznjaNeObstaja() {
        UUID voznjaId = UUID.randomUUID();
        when(voznjeRepozitorij.najdiPoId(voznjaId)).thenReturn(Optional.empty());

        assertThrows(VoznjaNeObstajaException.class, () ->
                voznjeStoritev.najdiPoId(uporabnikId, avtoId, voznjaId));
    }

    @Test
    void najdiPoIdVrzeIzjemoCeVoznjaPripadaDrugemuUporabniku() {
        UUID voznjaId = UUID.randomUUID();
        Voznja voznja = ustvariEntiteto(
                voznjaId, UUID.randomUUID(), avtoId, 12_000L, 60.0, 6.0,
                zacetek, konec, 3_600L);
        when(voznjeRepozitorij.najdiPoId(voznjaId)).thenReturn(Optional.of(voznja));

        assertThrows(VoznjaNeObstajaException.class, () ->
                voznjeStoritev.najdiPoId(uporabnikId, avtoId, voznjaId));
    }

    @Test
    void najdiPoIdVrzeIzjemoCeVoznjaPripadaDrugemuAvtomobilu() {
        UUID voznjaId = UUID.randomUUID();
        Voznja voznja = ustvariEntiteto(
                voznjaId, uporabnikId, UUID.randomUUID(), 12_000L, 60.0, 6.0,
                zacetek, konec, 3_600L);
        when(voznjeRepozitorij.najdiPoId(voznjaId)).thenReturn(Optional.of(voznja));

        assertThrows(VoznjaNeObstajaException.class, () ->
                voznjeStoritev.najdiPoId(uporabnikId, avtoId, voznjaId));
    }

    @Test
    void najdiVseVrneSamoVoznjePrijavljenegaUporabnikaZaAvto() {
        Voznja mojaVoznja = ustvariEntiteto(
                UUID.randomUUID(), uporabnikId, avtoId, 10_000L, 50.0, 5.0,
                zacetek, konec, 3_600L);
        Voznja drugegaUporabnika = ustvariEntiteto(
                UUID.randomUUID(), UUID.randomUUID(), avtoId, 20_000L, 60.0, 6.0,
                zacetek, konec, 3_600L);

        when(voznjeRepozitorij.najdiVseZaAvto(avtoId))
                .thenReturn(List.of(mojaVoznja, drugegaUporabnika));

        List<VoznjaZapis> rezultat = voznjeStoritev.najdiVse(uporabnikId, avtoId);

        assertEquals(1, rezultat.size());
        assertEquals(mojaVoznja.id, rezultat.get(0).getId());
    }

    @Test
    void izracunajStatistikoIzracunaVsoteInPovprecja() {
        Voznja prva = ustvariEntiteto(
                UUID.randomUUID(), uporabnikId, avtoId, 100_000L, 100.0, 8.0,
                zacetek, zacetek.plusHours(1), 3_600L);
        Voznja druga = ustvariEntiteto(
                UUID.randomUUID(), uporabnikId, avtoId, 100_000L, 100.0, 6.0,
                zacetek.plusDays(1), zacetek.plusDays(1).plusHours(1), 3_600L);

        when(voznjeRepozitorij.najdiVseZaAvto(avtoId))
                .thenReturn(List.of(prva, druga));

        VoznjeStatistikaZapis rezultat = voznjeStoritev.izracunajStatistiko(
                uporabnikId, avtoId,
                LocalDate.parse("2026-01-10"),
                LocalDate.parse("2026-01-11"));

        assertEquals(2, rezultat.getSteviloVoznj());
        assertEquals(200_000L, rezultat.getSkupnaRazdalja());
        assertEquals(7_200L, rezultat.getSkupniCasVoznje());
        assertEquals(100.0, rezultat.getPovprecnaHitrost(), 0.0001);
        assertEquals(7.0, rezultat.getPovprecnaPoraba(), 0.0001);
        assertEquals(14.0, rezultat.getSkupnaPorabaGoriva(), 0.0001);
        assertEquals(2, rezultat.getVoznje().size());
    }

    @Test
    void izracunajStatistikoVkljuciZacetniInKončniDatumObdobja() {
        Voznja predObdobjem = ustvariEntiteto(
                UUID.randomUUID(), uporabnikId, avtoId, 10_000L, 50.0, 5.0,
                zacetek.minusDays(1), konec.minusDays(1), 3_600L);
        Voznja naZacetnemDatumu = ustvariEntiteto(
                UUID.randomUUID(), uporabnikId, avtoId, 20_000L, 50.0, 5.0,
                zacetek, konec, 3_600L);
        Voznja naKoncnemDatumu = ustvariEntiteto(
                UUID.randomUUID(), uporabnikId, avtoId, 30_000L, 50.0, 5.0,
                zacetek.plusDays(1), konec.plusDays(1), 3_600L);

        when(voznjeRepozitorij.najdiVseZaAvto(avtoId))
                .thenReturn(List.of(predObdobjem, naZacetnemDatumu, naKoncnemDatumu));

        VoznjeStatistikaZapis rezultat = voznjeStoritev.izracunajStatistiko(
                uporabnikId, avtoId,
                LocalDate.parse("2026-01-10"),
                LocalDate.parse("2026-01-11"));

        assertEquals(2, rezultat.getSteviloVoznj());
        assertEquals(50_000L, rezultat.getSkupnaRazdalja());
    }

    @Test
    void izracunajStatistikoVrneNicelneVrednostiZaPraznoObdobje() {
        when(voznjeRepozitorij.najdiVseZaAvto(avtoId)).thenReturn(List.of());

        VoznjeStatistikaZapis rezultat = voznjeStoritev.izracunajStatistiko(
                uporabnikId, avtoId,
                LocalDate.parse("2026-01-10"),
                LocalDate.parse("2026-01-11"));

        assertEquals(0, rezultat.getSteviloVoznj());
        assertEquals(0L, rezultat.getSkupnaRazdalja());
        assertEquals(0L, rezultat.getSkupniCasVoznje());
        assertEquals(0.0, rezultat.getPovprecnaHitrost());
        assertEquals(0.0, rezultat.getPovprecnaPoraba());
        assertEquals(0.0, rezultat.getSkupnaPorabaGoriva());
    }

    @Test
    void izracunajStatistikoZavrneManjkajoceDatume() {
        assertAll(
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.izracunajStatistiko(
                                uporabnikId, avtoId, null, LocalDate.now())),
                () -> assertThrows(NeveljavnaVoznjaException.class, () ->
                        voznjeStoritev.izracunajStatistiko(
                                uporabnikId, avtoId, LocalDate.now(), null))
        );

        verifyNoInteractions(voznjeRepozitorij);
    }

    @Test
    void izracunajStatistikoZavrneObdobjeKjerJeKonecPredZacetkom() {
        assertThrows(NeveljavnaVoznjaException.class, () ->
                voznjeStoritev.izracunajStatistiko(
                        uporabnikId, avtoId,
                        LocalDate.parse("2026-01-11"),
                        LocalDate.parse("2026-01-10")));

        verifyNoInteractions(voznjeRepozitorij);
    }

    @Test
    void izracunajPrevozenaRazdaljaVrneVsotoZaObdobje() {
        Voznja vObdobju1 = ustvariEntiteto(
                UUID.randomUUID(), uporabnikId, avtoId, 15_000L, 50.0, 5.0,
                zacetek, konec, 3_600L);
        Voznja vObdobju2 = ustvariEntiteto(
                UUID.randomUUID(), uporabnikId, avtoId, 25_000L, 50.0, 5.0,
                zacetek.plusDays(1), konec.plusDays(1), 3_600L);
        Voznja zunajObdobja = ustvariEntiteto(
                UUID.randomUUID(), uporabnikId, avtoId, 100_000L, 50.0, 5.0,
                zacetek.plusDays(5), konec.plusDays(5), 3_600L);

        when(voznjeRepozitorij.najdiVseZaAvto(avtoId))
                .thenReturn(List.of(vObdobju1, vObdobju2, zunajObdobja));

        Long rezultat = voznjeStoritev.izracunajPrevozenaRazdalja(
                uporabnikId, avtoId,
                LocalDate.parse("2026-01-10"),
                LocalDate.parse("2026-01-11"));

        assertEquals(40_000L, rezultat);
    }

    @Test
    void izracunajPrevozenaRazdaljaZavrneManjkajocZacetniDatum() {
        assertThrows(NeveljavnaVoznjaException.class, () ->
                voznjeStoritev.izracunajPrevozenaRazdalja(
                        uporabnikId, avtoId, null, LocalDate.now()));

        verifyNoInteractions(voznjeRepozitorij);
    }

    @Test
    void izracunajPrevozenaRazdaljaZavrneNeveljavnoObdobje() {
        assertThrows(NeveljavnaVoznjaException.class, () ->
                voznjeStoritev.izracunajPrevozenaRazdalja(
                        uporabnikId, avtoId,
                        LocalDate.parse("2026-01-11"),
                        LocalDate.parse("2026-01-10")));

        verifyNoInteractions(voznjeRepozitorij);
    }

    private Voznja ustvariEntiteto(
            UUID id,
            UUID lastnikId,
            UUID voziloId,
            Long razdalja,
            Double hitrost,
            Double poraba,
            OffsetDateTime od,
            OffsetDateTime doDatuma,
            Long trajanje) {

        Voznja voznja = new Voznja();
        voznja.id = id;
        voznja.uporabnikId = lastnikId;
        voznja.avtoId = voziloId;
        voznja.prevozenaRazdalja = razdalja;
        voznja.povprecnaHitrost = hitrost;
        voznja.povprecnaPoraba = poraba;
        voznja.zacetekVoznje = od;
        voznja.konecVoznje = doDatuma;
        voznja.trajanjeVoznje = trajanje;
        return voznja;
    }
}
