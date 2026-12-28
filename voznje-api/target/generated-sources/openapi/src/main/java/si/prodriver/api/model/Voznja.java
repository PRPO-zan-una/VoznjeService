package si.prodriver.api.model;

import java.time.OffsetDateTime;
import java.util.UUID;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;



@JsonTypeName("Voznja")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-28T13:13:30.302287200+01:00[Europe/Ljubljana]", comments = "Generator version: 7.26.0")
public class Voznja   {
  private Long prevozenaRazdalja;
  private Double povprecnaHitrost;
  private Double povprecnaPoraba;
  private OffsetDateTime zacetekVoznje;
  private OffsetDateTime konecVoznje;
  private UUID id;
  private UUID uporabnikId;
  private UUID avtoId;
  private Long trajanjeVoznje;

  public Voznja() {
  }

  /**
   * Prevožena razdalja v metrih
   * minimum: 0
   **/
  public Voznja prevozenaRazdalja(Long prevozenaRazdalja) {
    this.prevozenaRazdalja = prevozenaRazdalja;
    return this;
  }

  
  @JsonProperty(required = true, value = "prevozena_razdalja")
  @NotNull  @Min(0L)public Long getPrevozenaRazdalja() {
    return prevozenaRazdalja;
  }

  @JsonProperty(required = true, value = "prevozena_razdalja")
  public void setPrevozenaRazdalja(Long prevozenaRazdalja) {
    this.prevozenaRazdalja = prevozenaRazdalja;
  }

  /**
   * Povprečna hitrost v km/h
   * minimum: 0
   **/
  public Voznja povprecnaHitrost(Double povprecnaHitrost) {
    this.povprecnaHitrost = povprecnaHitrost;
    return this;
  }

  
  @JsonProperty(required = true, value = "povprecna_hitrost")
  @NotNull  @DecimalMin("0")public Double getPovprecnaHitrost() {
    return povprecnaHitrost;
  }

  @JsonProperty(required = true, value = "povprecna_hitrost")
  public void setPovprecnaHitrost(Double povprecnaHitrost) {
    this.povprecnaHitrost = povprecnaHitrost;
  }

  /**
   * Povprečna poraba goriva v litrih na 100 km
   * minimum: 0
   **/
  public Voznja povprecnaPoraba(Double povprecnaPoraba) {
    this.povprecnaPoraba = povprecnaPoraba;
    return this;
  }

  
  @JsonProperty(required = true, value = "povprecna_poraba")
  @NotNull  @DecimalMin("0")public Double getPovprecnaPoraba() {
    return povprecnaPoraba;
  }

  @JsonProperty(required = true, value = "povprecna_poraba")
  public void setPovprecnaPoraba(Double povprecnaPoraba) {
    this.povprecnaPoraba = povprecnaPoraba;
  }

  /**
   * Datum in čas začetka vožnje
   **/
  public Voznja zacetekVoznje(OffsetDateTime zacetekVoznje) {
    this.zacetekVoznje = zacetekVoznje;
    return this;
  }

  
  @JsonProperty(required = true, value = "zacetek_voznje")
  @NotNull public OffsetDateTime getZacetekVoznje() {
    return zacetekVoznje;
  }

  @JsonProperty(required = true, value = "zacetek_voznje")
  public void setZacetekVoznje(OffsetDateTime zacetekVoznje) {
    this.zacetekVoznje = zacetekVoznje;
  }

  /**
   * Datum in čas konca vožnje
   **/
  public Voznja konecVoznje(OffsetDateTime konecVoznje) {
    this.konecVoznje = konecVoznje;
    return this;
  }

  
  @JsonProperty(required = true, value = "konec_voznje")
  @NotNull public OffsetDateTime getKonecVoznje() {
    return konecVoznje;
  }

  @JsonProperty(required = true, value = "konec_voznje")
  public void setKonecVoznje(OffsetDateTime konecVoznje) {
    this.konecVoznje = konecVoznje;
  }

  /**
   * ID vožnje
   **/
  public Voznja id(UUID id) {
    this.id = id;
    return this;
  }

  
  @JsonProperty(required = true, value = "id")
  @NotNull public UUID getId() {
    return id;
  }

  @JsonProperty(required = true, value = "id")
  public void setId(UUID id) {
    this.id = id;
  }

  /**
   * ID uporabnika
   **/
  public Voznja uporabnikId(UUID uporabnikId) {
    this.uporabnikId = uporabnikId;
    return this;
  }

  
  @JsonProperty(required = true, value = "uporabnik_id")
  @NotNull public UUID getUporabnikId() {
    return uporabnikId;
  }

  @JsonProperty(required = true, value = "uporabnik_id")
  public void setUporabnikId(UUID uporabnikId) {
    this.uporabnikId = uporabnikId;
  }

  /**
   * ID avtomobila
   **/
  public Voznja avtoId(UUID avtoId) {
    this.avtoId = avtoId;
    return this;
  }

  
  @JsonProperty(required = true, value = "avto_id")
  @NotNull public UUID getAvtoId() {
    return avtoId;
  }

  @JsonProperty(required = true, value = "avto_id")
  public void setAvtoId(UUID avtoId) {
    this.avtoId = avtoId;
  }

  /**
   * Trajanje vožnje v sekundah
   **/
  public Voznja trajanjeVoznje(Long trajanjeVoznje) {
    this.trajanjeVoznje = trajanjeVoznje;
    return this;
  }

  
  @JsonProperty(required = true, value = "trajanje_voznje")
  @NotNull public Long getTrajanjeVoznje() {
    return trajanjeVoznje;
  }

  @JsonProperty(required = true, value = "trajanje_voznje")
  public void setTrajanjeVoznje(Long trajanjeVoznje) {
    this.trajanjeVoznje = trajanjeVoznje;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Voznja voznja = (Voznja) o;
    return Objects.equals(this.prevozenaRazdalja, voznja.prevozenaRazdalja) &&
        Objects.equals(this.povprecnaHitrost, voznja.povprecnaHitrost) &&
        Objects.equals(this.povprecnaPoraba, voznja.povprecnaPoraba) &&
        Objects.equals(this.zacetekVoznje, voznja.zacetekVoznje) &&
        Objects.equals(this.konecVoznje, voznja.konecVoznje) &&
        Objects.equals(this.id, voznja.id) &&
        Objects.equals(this.uporabnikId, voznja.uporabnikId) &&
        Objects.equals(this.avtoId, voznja.avtoId) &&
        Objects.equals(this.trajanjeVoznje, voznja.trajanjeVoznje);
  }

  @Override
  public int hashCode() {
    return Objects.hash(prevozenaRazdalja, povprecnaHitrost, povprecnaPoraba, zacetekVoznje, konecVoznje, id, uporabnikId, avtoId, trajanjeVoznje);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Voznja {\n");
    
    sb.append("    prevozenaRazdalja: ").append(toIndentedString(prevozenaRazdalja)).append("\n");
    sb.append("    povprecnaHitrost: ").append(toIndentedString(povprecnaHitrost)).append("\n");
    sb.append("    povprecnaPoraba: ").append(toIndentedString(povprecnaPoraba)).append("\n");
    sb.append("    zacetekVoznje: ").append(toIndentedString(zacetekVoznje)).append("\n");
    sb.append("    konecVoznje: ").append(toIndentedString(konecVoznje)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    uporabnikId: ").append(toIndentedString(uporabnikId)).append("\n");
    sb.append("    avtoId: ").append(toIndentedString(avtoId)).append("\n");
    sb.append("    trajanjeVoznje: ").append(toIndentedString(trajanjeVoznje)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }


}
