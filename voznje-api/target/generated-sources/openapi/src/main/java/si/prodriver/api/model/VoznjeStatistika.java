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
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-20T13:45:50.621884500+01:00[Europe/Budapest]", comments = "Generator version: 7.26.0")
public class VoznjeStatistika   {
  private Integer steviloVoznj;
  private Long skupnaRazdalja;
  private Double povprecnaHitrost;
  private Double povprecnaPoraba;
  private List<@Valid Voznja> voznje = new ArrayList<>();

  public VoznjeStatistika() {
  }

  /**
   **/
  public VoznjeStatistika steviloVoznj(Integer steviloVoznj) {
    this.steviloVoznj = steviloVoznj;
    return this;
  }

  
  @JsonProperty("stevilo_voznj")
  public Integer getSteviloVoznj() {
    return steviloVoznj;
  }

  @JsonProperty("stevilo_voznj")
  public void setSteviloVoznj(Integer steviloVoznj) {
    this.steviloVoznj = steviloVoznj;
  }

  /**
   **/
  public VoznjeStatistika skupnaRazdalja(Long skupnaRazdalja) {
    this.skupnaRazdalja = skupnaRazdalja;
    return this;
  }

  
  @JsonProperty("skupna_razdalja")
  public Long getSkupnaRazdalja() {
    return skupnaRazdalja;
  }

  @JsonProperty("skupna_razdalja")
  public void setSkupnaRazdalja(Long skupnaRazdalja) {
    this.skupnaRazdalja = skupnaRazdalja;
  }

  /**
   **/
  public VoznjeStatistika povprecnaHitrost(Double povprecnaHitrost) {
    this.povprecnaHitrost = povprecnaHitrost;
    return this;
  }

  
  @JsonProperty("povprecna_hitrost")
  public Double getPovprecnaHitrost() {
    return povprecnaHitrost;
  }

  @JsonProperty("povprecna_hitrost")
  public void setPovprecnaHitrost(Double povprecnaHitrost) {
    this.povprecnaHitrost = povprecnaHitrost;
  }

  /**
   **/
  public VoznjeStatistika povprecnaPoraba(Double povprecnaPoraba) {
    this.povprecnaPoraba = povprecnaPoraba;
    return this;
  }

  
  @JsonProperty("povprecna_poraba")
  public Double getPovprecnaPoraba() {
    return povprecnaPoraba;
  }

  @JsonProperty("povprecna_poraba")
  public void setPovprecnaPoraba(Double povprecnaPoraba) {
    this.povprecnaPoraba = povprecnaPoraba;
  }

  /**
   **/
  public VoznjeStatistika voznje(List<@Valid Voznja> voznje) {
    this.voznje = voznje;
    return this;
  }

  
  @JsonProperty("voznje")
  public List<@Valid Voznja> getVoznje() {
    return voznje;
  }

  @JsonProperty("voznje")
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
        Objects.equals(this.povprecnaHitrost, voznjeStatistika.povprecnaHitrost) &&
        Objects.equals(this.povprecnaPoraba, voznjeStatistika.povprecnaPoraba) &&
        Objects.equals(this.voznje, voznjeStatistika.voznje);
  }

  @Override
  public int hashCode() {
    return Objects.hash(steviloVoznj, skupnaRazdalja, povprecnaHitrost, povprecnaPoraba, voznje);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VoznjeStatistika {\n");
    
    sb.append("    steviloVoznj: ").append(toIndentedString(steviloVoznj)).append("\n");
    sb.append("    skupnaRazdalja: ").append(toIndentedString(skupnaRazdalja)).append("\n");
    sb.append("    povprecnaHitrost: ").append(toIndentedString(povprecnaHitrost)).append("\n");
    sb.append("    povprecnaPoraba: ").append(toIndentedString(povprecnaPoraba)).append("\n");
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
