package be.ehb.demo.sorteren;

import java.util.Comparator;

public class PrijsAflopend implements Comparator<Product> {

    @Override
    public int compare(Product o1, Product o2) {
        return (int)(o2.getPrijs() - o1.getPrijs());
    }
}
