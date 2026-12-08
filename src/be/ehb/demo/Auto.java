package be.ehb.demo;

public class Auto {

    private Merk merk;
    private String model;

    public Auto(Merk merk, String model) {
        this.merk = merk;
        this.model = model;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "merk=" + merk +
                ", model='" + model + '\'' +
                '}';
    }
}
