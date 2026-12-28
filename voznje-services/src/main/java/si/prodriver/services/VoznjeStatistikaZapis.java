package si.prodriver.services;

import java.util.List;

/**
 * Notranji zapis statistike voženj.
 * Uporablja se znotraj poslovne logike in ni neposredno API-model.
 */
public class VoznjeStatistikaZapis {

    private Integer steviloVoznj;
    private Long skupnaRazdalja;
    private Long skupniCasVoznje;
    private Double povprecnaHitrost;
    private Double povprecnaPoraba;
    private Double skupnaPorabaGoriva;
    private List<VoznjaZapis> voznje;

    public Integer getSteviloVoznj() {
        return steviloVoznj;
    }

    public void setSteviloVoznj(Integer steviloVoznj) {
        this.steviloVoznj = steviloVoznj;
    }

    public Long getSkupnaRazdalja() {
        return skupnaRazdalja;
    }

    public void setSkupnaRazdalja(Long skupnaRazdalja) {
        this.skupnaRazdalja = skupnaRazdalja;
    }

    public Long getSkupniCasVoznje() {
        return skupniCasVoznje;
    }

    public void setSkupniCasVoznje(Long skupniCasVoznje) {
        this.skupniCasVoznje = skupniCasVoznje;
    }

    public Double getPovprecnaHitrost() {
        return povprecnaHitrost;
    }

    public void setPovprecnaHitrost(Double povprecnaHitrost) {
        this.povprecnaHitrost = povprecnaHitrost;
    }

    public Double getPovprecnaPoraba() {
        return povprecnaPoraba;
    }

    public void setPovprecnaPoraba(Double povprecnaPoraba) {
        this.povprecnaPoraba = povprecnaPoraba;
    }

    public Double getSkupnaPorabaGoriva() {
        return skupnaPorabaGoriva;
    }

    public void setSkupnaPorabaGoriva(Double skupnaPorabaGoriva) {
        this.skupnaPorabaGoriva = skupnaPorabaGoriva;
    }

    public List<VoznjaZapis> getVoznje() {
        return voznje;
    }

    public void setVoznje(List<VoznjaZapis> voznje) {
        this.voznje = voznje;
    }
}