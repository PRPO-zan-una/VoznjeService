
package si.prodriver.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;

@QuarkusTest
class VoznjaVirTest {

    // USTVARJANJE VOŽENJ
    @Test
    void uspesnoUstvarjanjeVoznjeVrne201() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        String voznjaId =
                given()
                    .contentType(ContentType.JSON)
                    .body(voznja)
                .when()
                    .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                            uporabnikId, avtoId)
                .then()
                    .statusCode(201)
                    .body("id", notNullValue())
                    .body("uporabnik_id", equalTo(uporabnikId.toString()))
                    .body("avto_id", equalTo(avtoId.toString()))
                    .body("prevozena_razdalja", equalTo(12400))
                    .body("povprecna_hitrost", equalTo(38.5f))
                    .body("povprecna_poraba", equalTo(6.8f))
                    .body("trajanje_voznje", equalTo(2100))
                    .extract()
                    .path("id");

        given()
                .when()
                    .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje/{voznjaId}",
                            uporabnikId, avtoId, voznjaId)
                .then()
                    .statusCode(200)
                    .body("id", equalTo(voznjaId))
                    .body("prevozena_razdalja", equalTo(12400));
    }

    @Test
    void neobstojecaVoznjaVrne404() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();
        UUID voznjaId = UUID.randomUUID();

        given()
            .when()
                .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje/{voznjaId}",
                        uporabnikId, avtoId, voznjaId)
            .then()
                .statusCode(404);
    }

    @Test
    void negativnaRazdaljaVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", -100,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    @Test
    void negativnaPovprecnaHitrostVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", -10.0,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    @Test
    void negativnaPovprecnaPorabaVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", -5.0,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    @Test
    void konecVoznjePredZacetkomVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:50:00+01:00",
                "konec_voznje", "2026-12-28T08:15:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    // STATISTIKA VOŽENJ

    @Test
    void statistikaBrezVoznjeVrnePraznoStatistiko() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        given()
            .queryParam("od", "2026-12-01")
            .queryParam("do", "2026-12-28")
        .when()
            .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(200)
            .body("stevilo_voznj", equalTo(0))
            .body("skupna_razdalja", equalTo(0));
    }

    @Test
    void neveljavnoObdobjeStatistikeVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        given()
            .queryParam("od", "2026-12-28")
            .queryParam("do", "2026-12-01")
        .when()
            .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    // SKUPNA PREVOŽENA RAZDALJA
    @Test
    void prevozenaRazdaljaBrezVoznjeVrneNic() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        given()
            .queryParam("od", "2026-12-01")
            .queryParam("do", "2026-12-28")
        .when()
            .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje/razdalja",
                    uporabnikId, avtoId)
        .then()
            .statusCode(200)
            .body(equalTo("0"));
    }

    @Test
    void prevozenaRazdaljaVrnePravilnoVsotoVoznj() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> prvaVoznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(prvaVoznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(201);

        Map<String, Object> drugaVoznja = Map.of(
                "prevozena_razdalja", 7600,
                "povprecna_hitrost", 25.0,
                "povprecna_poraba", 7.5,
                "zacetek_voznje", "2026-12-28T10:00:00+01:00",
                "konec_voznje", "2026-12-28T10:40:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(drugaVoznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(201);

        // Preverimo skupno razdaljo obeh voženj.
        given()
            .queryParam("od", "2026-12-28")
            .queryParam("do", "2026-12-28")
        .when()
            .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje/razdalja",
                    uporabnikId, avtoId)
        .then()
            .statusCode(200)
            .body(equalTo("20000"));
    }


    // STATISTIKA VOZENJ
    @Test
    void statistikaVoznjVrnePravilneIzracune() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        // Prva vožnja: 12,4 km, 35 minut, poraba 6,8 l/100 km.
        Map<String, Object> prvaVoznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(prvaVoznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(201);

        // Druga vožnja: 7,6 km, 40 minut, poraba 7,5 l/100 km.
        Map<String, Object> drugaVoznja = Map.of(
                "prevozena_razdalja", 7600,
                "povprecna_hitrost", 25.0,
                "povprecna_poraba", 7.5,
                "zacetek_voznje", "2026-12-28T10:00:00+01:00",
                "konec_voznje", "2026-12-28T10:40:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(drugaVoznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(201);

        // Preverimo statistiko obeh voženj.
        given()
            .queryParam("od", "2026-12-28")
            .queryParam("do", "2026-12-28")
        .when()
            .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(200)
            .body("stevilo_voznj", equalTo(2))
            .body("skupna_razdalja", equalTo(20000))
            .body("skupni_cas_voznje", equalTo(4500))
            .body("povprecna_hitrost", is(16.0f))
            .body("povprecna_poraba", is(7.066f))
            .body("skupna_poraba_goriva", is(1.4132f))
            .body("voznje", hasSize(2));
    }

    @Test
    void manjkajocaPrevozenaRazdaljaVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    // MANJKAJOCE ZADEVE
    @Test
    void manjkajocaPovprecnaHitrostVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    @Test
    void manjkajocaPovprecnaPorabaVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    @Test
    void manjkajocZacetekVoznjeVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    @Test
    void manjkajocKonecVoznjeVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    // MEJNE VREDNOSTI
    @Test
    void nicelnaRazdaljaVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 0,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    @Test
    void nicelnaPovprecnaHitrostVrne400() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 0.0,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(400);
    }

    @Test
    void nicelnaPovprecnaPorabaVrne201() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 0.0,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(201)
        .body("povprecna_poraba", equalTo(0.0f));

    }   

    // PREVERJANJE LASTISTVA VOZENJ
    @Test
    void voznjaNapačnegaUporabnikaVrne404() {

        UUID uporabnikId = UUID.randomUUID();
        UUID drugUporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        String voznjaId = given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(201)
            .extract()
            .path("id");

        given()
        .when()
            .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje/{voznjaId}",
                    drugUporabnikId, avtoId, voznjaId)
        .then()
            .statusCode(404);
    }

    @Test
    void voznjaNapačnegaAvtomobilaVrne404() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();
        UUID drugAvtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        String voznjaId = given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(201)
            .extract()
            .path("id");

        given()
        .when()
            .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje/{voznjaId}",
                    uporabnikId, drugAvtoId, voznjaId)
        .then()
            .statusCode(404);
    }

    // NAPACNA STATISTIK
    @Test
    void statistikaNapačnegaUporabnikaVrnePraznoStatistiko() {

        UUID uporabnikId = UUID.randomUUID();
        UUID drugUporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(201);

        given()
            .queryParam("od", "2026-12-28")
            .queryParam("do", "2026-12-28")
        .when()
            .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    drugUporabnikId, avtoId)
        .then()
            .statusCode(200)
            .body("stevilo_voznj", equalTo(0))
            .body("skupna_razdalja", equalTo(0))
            .body("skupni_cas_voznje", equalTo(0))
            .body("povprecna_hitrost", equalTo(0.0f))
            .body("povprecna_poraba", equalTo(0.0f))
            .body("skupna_poraba_goriva", equalTo(0.0f))
            .body("voznje", hasSize(0));
    }

    @Test
    void statistikaNapačnegaAvtomobilaVrnePraznoStatistiko() {

        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();
        UUID drugAvtoId = UUID.randomUUID();

        Map<String, Object> voznja = Map.of(
                "prevozena_razdalja", 12400,
                "povprecna_hitrost", 38.5,
                "povprecna_poraba", 6.8,
                "zacetek_voznje", "2026-12-28T08:15:00+01:00",
                "konec_voznje", "2026-12-28T08:50:00+01:00"
        );

        given()
            .contentType(ContentType.JSON)
            .body(voznja)
        .when()
            .post("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, avtoId)
        .then()
            .statusCode(201);

        given()
            .queryParam("od", "2026-12-28")
            .queryParam("do", "2026-12-28")
        .when()
            .get("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje",
                    uporabnikId, drugAvtoId)
        .then()
            .statusCode(200)
            .body("stevilo_voznj", equalTo(0))
            .body("skupna_razdalja", equalTo(0))
            .body("skupni_cas_voznje", equalTo(0))
            .body("povprecna_hitrost", equalTo(0.0f))
            .body("povprecna_poraba", equalTo(0.0f))
            .body("skupna_poraba_goriva", equalTo(0.0f))
            .body("voznje", hasSize(0));
    }
}
