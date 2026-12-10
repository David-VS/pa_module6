package be.ehb.demo.sorteren;

//voor alle sort() methoden, zowel op collections voor lists en in treesets/treemaps
//natural ordening, onze standaard manier van sorteren
public class Product implements Comparable<Product>{

    private String naam;
    private double prijs;

    public Product(String naam, double prijs) {
        this.naam = naam;
        this.prijs = prijs;
    }

    public String getNaam() {
        return naam;
    }

    public void setNaam(String naam) {
        this.naam = naam;
    }

    public double getPrijs() {
        return prijs;
    }

    public void setPrijs(double prijs) {
        this.prijs = prijs;
    }

    @Override
    public String toString() {
        return "Product{" +
                "naam='" + naam + '\'' +
                ", prijs=" + prijs +
                '}';
    }

    @Override
    public int compareTo(Product o) {
        return this.naam.compareTo(o.naam);
    }
}
