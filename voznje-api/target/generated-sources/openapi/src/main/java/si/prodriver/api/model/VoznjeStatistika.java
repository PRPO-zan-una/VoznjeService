package si.prodriver.api.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import si.prodriver.api.model.Voznja;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;



@JsonTypeName("VoznjeStatistika")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-28T13:13:30.302287200+01:00[Europe/Ljubljana]", comments = "Generator version: 7.26.0")
public class VoznjeStatistika   {
  private Integer steviloVoznj;
  private Long skupnaRazdalja;
  private Long skupniCasVoznje;
  private Double povprecnaHitrost;
  private Double povprecnaPoraba;
  private Double skupnaPorabaGoriva;
  private List<@Valid Voznja> voznje = new ArrayList<>();

  public VoznjeStatistika() {
  }

  /**
   * Število voženj v obdobju
   **/
  public VoznjeStatistika steviloVoznj(Integer steviloVoznj) {
    this.steviloVoznj = steviloVoznj;
    return this;
  }

  
  @JsonProperty(required = true, value = "stevilo_voznj")
  @NotNull public Integer getSteviloVoznj() {
    return steviloVoznj;
  }

  @JsonProperty(required = true, value = "stevilo_voznj")
  public void setSteviloVoznj(Integer steviloVoznj) {
    this.steviloVoznj = steviloVoznj;
  }

  /**
   * Skupna razdalja v metrih
   **/
  public VoznjeStatistika skupnaRazdalja(Long skupnaRazdalja) {
    this.skupnaRazdalja = skupnaRazdalja;
    return this;
  }

  
  @JsonProperty(required = true, value = "skupna_razdalja")
  @NotNull public Long getSkupnaRazdalja() {
    return skupnaRazdalja;
  }

  @JsonProperty(required = true, value = "skupna_razdalja")
  public void setSkupnaRazdalja(Long skupnaRazdalja) {
    this.skupnaRazdalja = skupnaRazdalja;
  }

  /**
   * Skupni čas vožnje v sekundah
   **/
  public VoznjeStatistika skupniCasVoznje(Long skupniCasVoznje) {
    this.skupniCasVoznje = skupniCasVoznje;
    return this;
  }

  
  @JsonProperty(required = true, value = "skupni_cas_voznje")
  @NotNull public Long getSkupniCasVoznje() {
    return skupniCasVoznje;
  }

  @JsonProperty(required = true, value = "skupni_cas_voznje")
  public void setSkupniCasVoznje(Long skupniCasVoznje) {
    this.skupniCasVoznje = skupniCasVoznje;
  }

  /**
   * Skupna povprečna hitrost v km/h
   **/
  public VoznjeStatistika povprecnaHitrost(Double povprecnaHitrost) {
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
   * Utežena povprečna poraba v l/100 km
   **/
  public VoznjeStatistika povprecnaPoraba(Double povprecnaPoraba) {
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
   * Ocenjena skupna poraba goriva v litrih
   **/
  public VoznjeStatistika skupnaPorabaGoriva(Double skupnaPorabaGoriva) {
    this.skupnaPorabaGoriva = skupnaPorabaGoriva;
    return this;
  }

  
  @JsonProperty(required = true, value = "skupna_poraba_goriva")
  @NotNull public Double getSkupnaPorabaGoriva() {
    return skupnaPorabaGoriva;
  }

  @JsonProperty(required = true, value = "skupna_poraba_goriva")
  public void setSkupnaPorabaGoriva(Double skupnaPorabaGoriva) {
    this.skupnaPorabaGoriva = skupnaPorabaGoriva;
  }

  /**
   * Seznam posameznih voženj v obdobju
   **/
  public VoznjeStatistika voznje(List<@Valid Voznja> voznje) {
    this.voznje = voznje;
    return this;
  }

  
  @JsonProperty(required = true, value = "voznje")
  @NotNull public List<@Valid Voznja> getVoznje() {
    return voznje;
  }

  @JsonProperty(required = true, value = "voznje")
  public void setVoznje(List<@Valid Voznja> voznje) {
    this.voznje = voznje;
  }

  public VoznjeStatistika addVoznjeItem(Voznja voznjeItem) {
    if (this.voznje == null) {
      this.voznje = new ArrayList<>();
    }

    this.voznje.add(voznjeItem);
    return this;
  }

  public VoznjeStatistika removeVoznjeItem(Voznja voznjeItem) {
    if (voznjeItem != null && this.voznje != null) {
      this.voznje.remove(voznjeItem);
    }

    return this;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VoznjeStatistika voznjeStatistika = (VoznjeStatistika) o;
    return Objects.equals(this.steviloVoznj, voznjeStatistika.steviloVoznj) &&
        Objects.equals(this.skupnaRazdalja, voznjeStatistika.skupnaRazdalja) &&
        Objects.equals(this.skupniCasVoznje, voznjeStatistika.skupniCasVoznje) &&
        Objects.equals(this.povprecnaHitrost, voznjeStatistika.povprecnaHitrost) &&
        Objects.equals(this.povprecnaPoraba, voznjeStatistika.povprecnaPoraba) &&
        Objects.equals(this.skupnaPorabaGoriva, voznjeStatistika.skupnaPorabaGoriva) &&
        Objects.equals(this.voznje, voznjeStatistika.voznje);
  }

  @Override
  public int hashCode() {
    return Objects.hash(steviloVoznj, skupnaRazdalja, skupniCasVoznje, povprecnaHitrost, povprecnaPoraba, skupnaPorabaGoriva, voznje);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VoznjeStatistika {\n");
    
    sb.append("    steviloVoznj: ").append(toIndentedString(steviloVoznj)).append("\n");
    sb.append("    skupnaRazdalja: ").append(toIndentedString(skupnaRazdalja)).append("\n");
    sb.append("    skupniCasVoznje: ").append(toIndentedString(skupniCasVoznje)).append("\n");
    sb.append("    povprecnaHitrost: ").append(toIndentedString(povprecnaHitrost)).append("\n");
    sb.append("    povprecnaPoraba: ").append(toIndentedString(povprecnaPoraba)).append("\n");
    sb.append("    skupnaPorabaGoriva: ").append(toIndentedString(skupnaPorabaGoriva)).append("\n");
    sb.append("    voznje: ").append(toIndentedString(voznje)).append("\n");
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
