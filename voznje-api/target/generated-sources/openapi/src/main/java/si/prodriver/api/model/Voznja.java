package si.prodriver.api.model;

import java.time.LocalDate;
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
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-20T13:45:50.621884500+01:00[Europe/Budapest]", comments = "Generator version: 7.26.0")
public class Voznja   {
  private Long prevozenaRazdalja;
  private Double povprecnaHitrost;
  private Double povprecnaPoraba;
  private OffsetDateTime cas;
  private LocalDate datum;
  private UUID avtoId;
  private UUID uporabnikId;
  private UUID id;

  public Voznja() {
  }

  /**
   * Distance travelled
   **/
  public Voznja prevozenaRazdalja(Long prevozenaRazdalja) {
    this.prevozenaRazdalja = prevozenaRazdalja;
    return this;
  }

  
  @JsonProperty(required = true, value = "prevozena_razdalja")
  @NotNull public Long getPrevozenaRazdalja() {
    return prevozenaRazdalja;
  }

  @JsonProperty(required = true, value = "prevozena_razdalja")
  public void setPrevozenaRazdalja(Long prevozenaRazdalja) {
    this.prevozenaRazdalja = prevozenaRazdalja;
  }

  /**
   * Average speed
   **/
  public Voznja povprecnaHitrost(Double povprecnaHitrost) {
    this.povprecnaHitrost = povprecnaHitrost;
    return this;
  }

  
  @JsonProperty(required = true, value = "povprecna_hitrost")
  @NotNull public Double getPovprecnaHitrost() {
    return povprecnaHitrost;
  }

  @JsonProperty(required = true, value = "povprecna_hitrost")
  public void setPovprecnaHitrost(Double povprecnaHitrost) {
    this.povprecnaHitrost = povprecnaHitrost;
  }

  /**
   * Average fuel consumption
   **/
  public Voznja povprecnaPoraba(Double povprecnaPoraba) {
    this.povprecnaPoraba = povprecnaPoraba;
    return this;
  }

  
  @JsonProperty(required = true, value = "povprecna_poraba")
  @NotNull public Double getPovprecnaPoraba() {
    return povprecnaPoraba;
  }

  @JsonProperty(required = true, value = "povprecna_poraba")
  public void setPovprecnaPoraba(Double povprecnaPoraba) {
    this.povprecnaPoraba = povprecnaPoraba;
  }

  /**
   **/
  public Voznja cas(OffsetDateTime cas) {
    this.cas = cas;
    return this;
  }

  
  @JsonProperty(required = true, value = "cas")
  @NotNull public OffsetDateTime getCas() {
    return cas;
  }

  @JsonProperty(required = true, value = "cas")
  public void setCas(OffsetDateTime cas) {
    this.cas = cas;
  }

  /**
   **/
  public Voznja datum(LocalDate datum) {
    this.datum = datum;
    return this;
  }

  
  @JsonProperty(required = true, value = "datum")
  @NotNull public LocalDate getDatum() {
    return datum;
  }

  @JsonProperty(required = true, value = "datum")
  public void setDatum(LocalDate datum) {
    this.datum = datum;
  }

  /**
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
        Objects.equals(this.cas, voznja.cas) &&
        Objects.equals(this.datum, voznja.datum) &&
        Objects.equals(this.avtoId, voznja.avtoId) &&
        Objects.equals(this.uporabnikId, voznja.uporabnikId) &&
        Objects.equals(this.id, voznja.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(prevozenaRazdalja, povprecnaHitrost, povprecnaPoraba, cas, datum, avtoId, uporabnikId, id);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Voznja {\n");
    
    sb.append("    prevozenaRazdalja: ").append(toIndentedString(prevozenaRazdalja)).append("\n");
    sb.append("    povprecnaHitrost: ").append(toIndentedString(povprecnaHitrost)).append("\n");
    sb.append("    povprecnaPoraba: ").append(toIndentedString(povprecnaPoraba)).append("\n");
    sb.append("    cas: ").append(toIndentedString(cas)).append("\n");
    sb.append("    datum: ").append(toIndentedString(datum)).append("\n");
    sb.append("    avtoId: ").append(toIndentedString(avtoId)).append("\n");
    sb.append("    uporabnikId: ").append(toIndentedString(uporabnikId)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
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
