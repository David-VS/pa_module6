package be.ehb.demo;

import java.util.HashSet;
import java.util.TreeSet;

public class Main {
    static void main(String[] args) {

        //statisch
        String[] namenArray = new String[10];
        //Set -> verzameling gelijkaardige gegevens
        //     -> laat geen dubbele waarden toe

        //dynamisch, capaciteit kan aangepast worden
        Persoon p1 = new Persoon("David", "Van Steertegem", 176);
        Persoon p2 = new Persoon("Anas", "Ben Moussa", 183);
        Persoon p3 = new Persoon("Ayoub", "Amghar", 175);

        HashSet<Persoon> personenLijst = new HashSet<>();
        personenLijst.add(p1);
        personenLijst.add(p2);
        personenLijst.add(p3);

        TreeSet<Persoon> gesorteerdePersonenLijst = new TreeSet<>(personenLijst);

        System.out.println(personenLijst);
        System.out.println(gesorteerdePersonenLijst);

        //set heeft geen index, for each is een oplossing
        for(Persoon element : gesorteerdePersonenLijst){
            System.out.println(element);
        }
    }
}
