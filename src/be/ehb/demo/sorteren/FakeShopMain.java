package be.ehb.demo.sorteren;

import java.util.ArrayList;
import java.util.Collections;

public class FakeShopMain {

    static void main(String[] args) {
        ArrayList<Product> producten = new ArrayList<>();

        producten.add(new Product("Laptop", 899.99));
        producten.add(new Product("Muis", 24.50));
        producten.add(new Product("Toetsenbord", 49.99));
        producten.add(new Product("Monitor", 199.95));
        producten.add(new Product("Headset", 59.90));
        producten.add(new Product("Smartphone", 699.00));
        producten.add(new Product("Tablet", 349.99));
        producten.add(new Product("USB-stick", 12.50));
        producten.add(new Product("Webcam", 39.95));
        producten.add(new Product("Printer", 129.99));

        System.out.println(producten);
        Collections.sort(producten);
        System.out.println("alfabetisch " + producten);
        Collections.sort(producten, SortingMethods.prijsOplopend);
        System.out.println("prijs oplopend " + producten);
    }
}
