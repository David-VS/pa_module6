package be.ehb.demo.sorteren;

import java.util.Comparator;

public class SortingMethods {

    //total ordening, extra sorteermethodes
    public static Comparator<Product> prijsOplopend = new Comparator<Product>() {
        //anonymous inner class
        @Override
        public int compare(Product o1, Product o2) {
            double tussenresultaat = o1.getPrijs() - o2.getPrijs();
            return (int)tussenresultaat;
        }
    };

    //kan ook via effectief klasse die de interface implementeerd, niet anonymous
    public static Comparator<Product> prijsAflopend = new PrijsAflopend();

    //lambda expression, arrow function
    //hoef je niet te kennen, interessante extra
    public static Comparator<Product> naamZnaarA = (Product o1, Product o2)->{
        return o2.getNaam().compareTo(o1.getNaam());
    };

}
