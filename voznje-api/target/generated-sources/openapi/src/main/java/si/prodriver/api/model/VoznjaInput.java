package si.prodriver.api.model;

import java.time.OffsetDateTime;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;



@JsonTypeName("VoznjaInput")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-28T13:13:30.302287200+01:00[Europe/Ljubljana]", comments = "Generator version: 7.26.0")
public class VoznjaInput   {
  private Long prevozenaRazdalja;
  private Double povprecnaHitrost;
  private Double povprecnaPoraba;
  private OffsetDateTime zacetekVoznje;
  private OffsetDateTime konecVoznje;

  public VoznjaInput() {
  }

  /**
   * Prevožena razdalja v metrih
   * minimum: 0
   **/
  public VoznjaInput prevozenaRazdalja(Long prevozenaRazdalja) {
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
  public VoznjaInput povprecnaHitrost(Double povprecnaHitrost) {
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
  public VoznjaInput povprecnaPoraba(Double povprecnaPoraba) {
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
  public VoznjaInput zacetekVoznje(OffsetDateTime zacetekVoznje) {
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
  public VoznjaInput konecVoznje(OffsetDateTime konecVoznje) {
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


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VoznjaInput voznjaInput = (VoznjaInput) o;
    return Objects.equals(this.prevozenaRazdalja, voznjaInput.prevozenaRazdalja) &&
        Objects.equals(this.povprecnaHitrost, voznjaInput.povprecnaHitrost) &&
        Objects.equals(this.povprecnaPoraba, voznjaInput.povprecnaPoraba) &&
        Objects.equals(this.zacetekVoznje, voznjaInput.zacetekVoznje) &&
        Objects.equals(this.konecVoznje, voznjaInput.konecVoznje);
  }

  @Override
  public int hashCode() {
    return Objects.hash(prevozenaRazdalja, povprecnaHitrost, povprecnaPoraba, zacetekVoznje, konecVoznje);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VoznjaInput {\n");
    
    sb.append("    prevozenaRazdalja: ").append(toIndentedString(prevozenaRazdalja)).append("\n");
    sb.append("    povprecnaHitrost: ").append(toIndentedString(povprecnaHitrost)).append("\n");
    sb.append("    povprecnaPoraba: ").append(toIndentedString(povprecnaPoraba)).append("\n");
    sb.append("    zacetekVoznje: ").append(toIndentedString(zacetekVoznje)).append("\n");
    sb.append("    konecVoznje: ").append(toIndentedString(konecVoznje)).append("\n");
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
