package instrukcja.warunkowa;

public class Main {
    public static void main(String[] args) {
        //https://kursjava.com/instrukcje-warunkowe/operatory-warunkowe-i-operator-zaprzeczenia/
        //https://kursjava.com/nowosci-w-java-14/#wyrazeniaSwitch
        //https://kursjava.com/instrukcje-warunkowe/instrukcja-switch/
        //https://stormit.pl/switch-case/
        //https://www.samouczekprogramisty.pl/petle-i-instrukcje-warunkowe-w-jezyku-java/ operatory logiczne


        // sprawdz czy liczba jest wieksza, rowna badz mniejsza od 10
        // jesli liczba jest wieksza od 10 to wyswietlamy ze liczba jest wieksza od 10

        int a = 9;

        // if(warunek)
        /*
         * = przypisanie
         * == rowna sie
         * != nierówna się
         * && logiczne i (and, koniunkcja)
         * || logiczne lub(or, alternatywa)
         * % modulo
         */


        if (a > 10) {
            System.out.println("Liczba " + a + " jest wieksza od 10");
        } else if (a < 10) {
            System.out.println("Liczba" + a + " jest mneijsza od 10");
        } else {
            System.out.println("Liczba " + a + " jest rowna 10");
        }

        System.out.println("\n");


        System.out.println(3 == 4); // falsz
        System.out.println(3 != 4); // prawda

        // oba zdania musza byc true aby calosc byla true
        System.out.println(2 < 3 && 5 < 4); // falsz

        // wystarczy ze jedno zdanie bedzie teue zeby calosc byla true
        System.out.println(2 < 3 || 5 < 4); //prawda

        // modulo % - reszta z dzielenia
        System.out.println("Parzystosc: " + (7 % 2 == 0));


        // Sprawdz czy podana liczba jest  wieksza od 0, rowna 0 czy mniejsza od 0
        int b = 0;
        if (b > 0) {
            System.out.println(b + " jest wieksza od 0");
        } else if (b < 0) {
            System.out.println(b + " jest mniejsza od 0");
        } else {
            System.out.println(b + " jest rowna 0");
        }


        System.out.println("\n");
        // Metoda length() na zmiennej string zwraca dlugosc Stringa
        // 2. Napisz kod ktory sprawdzi czy podany string jest dluzszy niz 10 znakow, badz rowny 10 znakow, badz jest krotszy niz 10 znakow

        String imie = "Krystiansa";

        if (imie.length() > 10) {
            System.out.println(imie + "jest dluzszy niz 10 znakow");
        } else if (imie.length() < 10) {
            System.out.println(imie + " jest krotszy niz 10 znakow");
        } else {
            System.out.println(imie + " jest rowny 10 znakow");
        }

        System.out.println("\n");

        // 3 Sprawdz czy podana liczba typu double nalezy do przedzialu (1,4) czy moze [6,8] czy jest spoza przedzialu
        double c = 10.212;
        if (c > 1 && c < 4) {
            System.out.println(c + " nalezy do przedzialu (1,4)");
        } else if (c >= 6 && c <= 8) {
            System.out.println(c + " nalezy do przedzialu [6,8]");
        } else {
            System.out.println(c + " nie nazlezy do zadnego z pwoyzszych przexizalow");
        }


        System.out.println("\n");


        // 4 sprawdz czy podana liczba jest parzysta czy nie, jesli tak to komunikat: jest parzysta ---- jesli nie to: jest nieparzysta
        int d = 6;
        if (d % 2 == 0) {
            System.out.println(d + " jest parzysta");
        } else if (d % 2 != 0) {
            System.out.println(d + " jest nieparzysta");
        }
        System.out.println("\n");


        // 5 sprawdz czy srednia arytmetyczna dwoch liczb typu double jest wieksza od 4 czy nie
        double f = 5.24;
        double g = 4.43;
        if ((f + g) / 2 > 4) {
            System.out.println("średnia arytmetyczna jest wieksza od 4");
        } else {
            System.out.println("średnia arytmetyczna jest mniejsza od 4");

        }


        // 6 Z dwoch podanych liczb, sprawdz ktora jest wieksza i napisz o ile
        // Czyli dla liczb 3 i 5 powinnismy dostac output: 5 jest wieksze od 3 o 2
        int h = 45;
        int j = 61;
        if (h > j) {
            System.out.println("liczba h jest wieksza od liczby j o " + (h - j));
        } else {
            System.out.println("liczba j jest wieksza od liczby h o " + (j - h));
        }

        // 7 Z trzech podanych liczb znajdz najmniejsza
        System.out.println("\n");
        int l1 = 100, l2 = 70, l3 = 50;
        if (l1 < l2 && l1 < l3) {
            System.out.println(l1 + " jest najmniejsza");
        } else if (l2 < l1 && l2 < l3) {
            System.out.println(l2 + " jest najmniejsza");
        } else {
            System.out.println(l3 + " jest najmniejsza");
        }


        // TODO: Praca domowa - nauczyc sie instrukcji warunkowej
        // Nastepny temat ktory bedziemy robic to petle: for, while, do while, while(true) - mile widziana moze jakas krotka notatka (?)
        // Znalezc oraz zaimpelmentowac konstrukcje switch(case)

        // utworz konstrikcje switch case dla ocen w dzienniku
        // switch case ma byc oparty o zmienna int o nazwie ocena
        int ocena = 1;
        System.out.println("\n");

        switch (ocena){
            case 1 -> System.out.println("niedostateczny");
            case 2 -> System.out.println("dopuszczajacy");
            case 3 -> System.out.println("dostateczny");
            case 4 -> System.out.println("dobry");
            case 5 -> System.out.println("bardzodobry");
            case 6 -> System.out.println("celujacy");
            default -> System.out.println("nie ma takiej oceny");
        };














    }
}





















