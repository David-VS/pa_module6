package be.ehb.demo;

import java.util.Objects;

public class Persoon implements Comparable<Persoon>{

    private String voornaam, achternaam;
    private int lengte;

    public Persoon(String voornaam, String achternaam, int lengte) {
        this.voornaam = voornaam;
        this.achternaam = achternaam;
        this.lengte = lengte;
    }

    public String getVoornaam() {
        return voornaam;
    }

    public void setVoornaam(String voornaam) {
        this.voornaam = voornaam;
    }

    public String getAchternaam() {
        return achternaam;
    }

    public void setAchternaam(String achternaam) {
        this.achternaam = achternaam;
    }

    public int getLengte() {
        return lengte;
    }

    public void setLengte(int lengte) {
        this.lengte = lengte;
    }



    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Persoon persoon = (Persoon) o;
        return Objects.equals(voornaam, persoon.voornaam) && Objects.equals(achternaam, persoon.achternaam);
    }

    @Override
    public int hashCode() {
        return Objects.hash(voornaam, achternaam);
    }

    @Override
    public String toString() {
        return "Persoon{" +
                "voornaam='" + voornaam + '\'' +
                ", achternaam='" + achternaam + '\'' +
                ", lengte=" + lengte +
                '}';
    }

    @Override
    public int compareTo(Persoon o) {
        return this.achternaam.compareTo(o.achternaam);
    }
}
