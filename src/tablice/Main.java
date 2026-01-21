package tablice;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // Nastepny temat: Tablice czyli kontenery danych
        // 1. Przypisanie elementow na poszczegolny indeks
        // 2. Stworzenie tablicy wraz z przypisaniem elementow w {}
        // 3. Przeiterowanie po calej tablicy (moze byc wyswietlenie zawartosci tablicy na konsoli) za pomoca petli for oraz for-each
        // 4. Klasa Arrays z wykorzystaniem metod sort oraz toString


        //TABLICE
        // indeks zaczyna sie od 0
        // typ danych[] nazwa tablicy = new typ[ilosc elementow]; lub typ danych[] nazwa tablicy = new typ[liczba elemntow];
        int[] tablicaPrzyklad = new int[10];

        //przypisanie wartosci dla wybranego indeksu naszej tablicy
        tablicaPrzyklad[2] = 3; // dla 3 indeksu w tabeli wartoscia jest 3

        // typ[] tablica = {wartosc1, wartosc2, wartosc3, ...}; tak jesli znasz juz wartosci jakie maja byc w tablicy
        int[] tablicaPrzykladW = {23, 212, 323, 323, 5443};
        System.out.println(Arrays.toString(tablicaPrzykladW));


        // przypisanie elementu na poszczegolny indeks
        int tt1w = tablicaPrzyklad[3]; // zmienna tt1w to 4 komorka w naszej tablicy

        //tworzenie tablicy wielowymiarowej
        // roznica polega na tym ze zamiast jednego nawiasu kwadratowego dajemy 2 lub wiecej w zaleznosci od tego
        // ile chcemy zeby tablica miala wymairow

        int[][] tablicaPrzyklad2 = new int[3][3];

        // przypisanie elementow za pomoca petli for
        System.out.println("\n");
        int[] tabpet = new int[10];
        for (int i = 0; i < tabpet.length; i++) {
            tabpet[i] = i + 1;
            System.out.print(tabpet[i] + " ");
        }
        System.out.println("\n");

        // wyswietlenie wartosci za pomoca petli foreach
        for (int element : tabpet) {
            System.out.print(element + " ");
        }

        // klasy toString i Array
        // metody Array
        //asList() - zwraca listową reprezentację tablicy
        //binarySearch() - wyszukuje parametr param w podanej tablicy array[]. Posiada przeciążone metody dla typów prostych,
        // a w przypadku typów obiektowych należy podać trzeci parametr, którym jest odpowiedni komparator.
        //equals() - porównuje dwie tablice dowolnych typów
        //fill() - metoda ta pozwala w łatwy sposób wypełnić całą tablicę odpowiednią wartością podaną jako argument.
        // Zaoszczędza nam to używania w tym celu pętli.
        //sort() - sortuje tablicę używając implementacji sortowania szybkiego (quicksort), które zapewnia logarytmiczną złożoność obliczeniową.
        // Pozwala zarówno na sortowanie tablic dowolnego typu (do typów obiektowych potrzebny odpowiedni komparator), a także ich pewnego zakresu.

        System.out.println("\n");

        //typTablicy[] nazwaTablicy = new typTablicy[rozmiar];
        String[] dniTygodnia = new String[7];

        //tablice indeksujemy od 0
        dniTygodnia[0] = "Poniedziałek";
        dniTygodnia[1] = "Wtorek";
        dniTygodnia[2] = "Sroda";
        dniTygodnia[3] = "Czwartek";

        System.out.println(dniTygodnia[1]);

        dniTygodnia[6] = "Niedziela";
        System.out.println(dniTygodnia[4]);

        System.out.println(Arrays.toString(dniTygodnia));
        System.out.println();

        //druga deklaracja tablicy
        String[] miesiace = {"Styczen", "Luty", "Marzec", "Kwiecien", "Maj"};

        //tablica.length - pole ktore zwraca dlugosc tablicy

        for (int x = 0; x < miesiace.length; x++) {
            System.out.print(miesiace[x] + " ");
        }


        // Zadeklaruj tablice intów dwoma sposobami, przypisz do nich wartosci, wypisz ich dlugosc i niektore elementy
        int[] tablicaint1 = new int[6];

        // zadeklaruj dynamicznie tablice imion damsko meskich
        String[] imiona = {"Pawel", "Liza", "Maria", "Krystian", "Patryk"};

        tablicaint1[0] = 23;
        tablicaint1[1] = -32;
        tablicaint1[2] = 2;
        tablicaint1[3] = -5;
        tablicaint1[4] = 1;

        System.out.println("dlugosc tablicy to " + tablicaint1.length);
        System.out.println(Arrays.toString(tablicaint1));

        System.out.println("\n");

        // 1. Wyswietl tylko liczby wieksze niz 4
        for (int element : tablicaint1) {
            if (element > 4) {
                System.out.print(element + " ");
            }
        }

        System.out.println("\n");
        // 2. Policz sume elementów tablicy
        int suma = 0;
        for (int element : tablicaint1) {
            suma += element;
        }
        System.out.println("suma elementow tablicy wynosi " + suma);
        System.out.println("\n");

        // 3. Wyswietl imiona ktorych dlugosc jest wieksza niz zadeklarowana liczba intowa
        int dlugosc = 3;

        for (String element : imiona) {
            if (element.length() > dlugosc) {
                System.out.print(element + " ");
            }
        }
        System.out.println("\n");


        // 4. Wyswietl imiona ktorych dlugosc jest parzysta
        for (String element : imiona) {
            if (element.length() % 2 == 0) {
                System.out.print(element + " ");
            }
        }
        System.out.println("\n");


        // 5. Dla tablicy intowej znajdz najwiekszy element
        int max = tablicaint1[0];

        for (int element : tablicaint1) {
            if (max < element) {
                max = element;
            }
        }

        System.out.println(max);
        System.out.println("\n");


        // 6. Dla tablicy stringowej znajdz najkrotsze imie
        String najkrotsza = imiona[0];

        for (String element : imiona) {
            if (element.length() < najkrotsza.length()) {
                najkrotsza = element;
            }
        }
        System.out.println(najkrotsza);
        System.out.println("\n");

        // 7. Policz ile w tablicy intowej jest elementow dodatnich a ile ujemnych
        // Wynik ma wygladac:
        // Dodatnich: <wartosc>
        // Ujemnych: <wartosc>
        int dodatnie = 0;
        int ujemne = 0;

        for (int element : tablicaint1) {
            if (element < 0) {
                dodatnie++;
            } else {
                ujemne++;
            }
        }
        // CTRL + ALT + L
        System.out.println("ilosc dodatnich liczb to: " + dodatnie);
        System.out.println("ilosc ujemnych liczb to: " + ujemne);
        System.out.println("\n");


    }
}

