package be.ehb.demo;

import java.util.*;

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

        //List
        //werkt met index achterliggend
        ArrayList<String> namenLijst = new ArrayList<>(6);
        namenLijst.add("Jan");
        namenLijst.add("Pieter");
        namenLijst.add("Pieter-Jan");
        namenLijst.remove(2);
        namenLijst.add("Jan");

        for(int i = 0; i < namenLijst.size(); i++){
            System.out.println(namenLijst.get(i));
        }

        Collections.sort(namenLijst);
        for(String naam : namenLijst){
            System.out.println(naam);
        }


        //Maps
        //keys / values pairs
        TreeMap<String, String> woordenboek = new TreeMap<>();
        woordenboek.put("Algoritme", "Woord dat programmeurs gebruiken als ze hun code niet kunnen uitleggen");
        woordenboek.put("binair", "talstelsel dat werkt met veelvouden van 2");
        woordenboek.put("binair", "keuze uit twee dingen zoals 0 en 1");

        System.out.println(woordenboek);

        TreeMap<String, Auto> carpark = new TreeMap<>();
        carpark.put("1 235 ABC", new Auto(Merk.AUDI, "A8"));
        carpark.replace("1 235 ABC", new Auto(Merk.RENAULT, "Megan"));
        carpark.put("1 789 ADF", new Auto(Merk.VOLKSWAGEN, "Golf tdi"));
        carpark.put("1 456 DFT", new Auto(Merk.BMW, "Roadster"));

        for(String key : carpark.keySet()){
            System.out.println(carpark.get(key));
        }

    }
}
