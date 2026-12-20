# VoznjeService

VoznjeService je organiziran kot trimodulni projekt Maven.

## Modules

- `voznje-api`: aplikacija Quarkus REST, definicija OpenAPI, generirani vmesniki in DTO-ji API-ja.
- `voznje-services`: aplikacijska/poslovna logika. Odvisen je od modula `voznje-persistence`.
- `voznje-persistence`: podatkovne entitete in repozitoriji.

Smer odvisnosti je:
```text
voznje-api -> voznje-services -> voznje-persistence
```

## Različice

- Java 21
- Quarkus 3.40.1.2
- OpenAPI Generator 7.26.0

## OpenAPI source of truth


- `createVoznja` for POST `/uporabnik/{uporabnikId}/avto/{avtoId}/voznje`
- `getVoznjeStatistika` for GET `/uporabnik/{uporabnikId}/avto/{avtoId}/voznje`

## Gradnja in zagon (Windows PowerShell)

Iz korenske mape repozitorija:

```powershell
.\mvnw.cmd -pl user-api -am clean generate-sources
.\mvnw.cmd clean package

```

Zagon aplikacije Quarkus:

```powershell
cd user-api
..\mvnw.cmd quarkus:dev

```

