
package petle;
import java.util.Locale;
import java.util.Scanner;

public class Main {
        public static void main(String[] args) {

        // TODO: zrob notatki z petli
        //pierwsze notatki petle ich typy i konstrukcje
        //1 petla while
        //wykorzystujemy kiedy liczba powtrzoen nie jest znanana
        // konstrukcja
        // while(warunek){
        //instrukcje do wykonania
        //}
        int licznik = 1;
        System.out.println("\n");


        while (licznik < 10) {
            System.out.println("to jest petla");
            licznik++; //++ przypisuje  wartosc o 1 wieksza
        }
        System.out.println("koniec petli");
        System.out.println("\n");

        //2 petla do while
        //wykona sie przynmajmniej raz warunek jest sprawdzany dopiero po wykonaniu
        //konstrukcja
        //do{
        //instrukcje
        //}
        //while(warunek);

        System.out.println("\n\n");

        int licznik2 = 0;

        do {
            System.out.println("to jest petla");
            licznik2++;
        } while (licznik2 < 10);
        System.out.println("koniec petli");
        System.out.println("\n");

        //3 petla for
        //uzywamy kiedy znamy dokladna ilosc powtorzen
        //konstrukcja
        //for(wyrażenie początkowe; warunek; modyfikatorLicznika){
        //instrukcje do wykonania
        //}

//        for (int i=0; i<10; i++){
//            System.out.println("to jest petla");
//        }
//        System.out.println("koniec");
//        System.out.println("\n");

        //4 petla foreach
        //stowrzona do tablic lub list polega na tym ze kazdego obiektu
        //konstruckcja
        //for(Typ_Obiektu nazwa_obiektu : nazwa_tablicy){ ... }
        //lub
        //for(Typ_Obiektu nazwa_obiektu : nazwa_kolekcji){ ... }


        System.out.println("\n\n");

        // ---------------------- zajecia -----------------------

        int a = 5;
        System.out.println(a); // 5

        // zwiekszenie zmiennej poprzez przypisanie nowej wartosci
        a = a + 3;
        System.out.println(a); // 8


        // zwiekszamy aktualna wartosc zmiennej o 2
        a += 2;
        System.out.println(a);


        // -= zmienjszamy aktualna wartosc o 3
        a -= 3;
        System.out.println(a);
        // *= mnozymy aktualna wartosc o 4
        a *= 4;
        System.out.println(a);

        // /= dzielimy aktualna wartosc o 2
        a /= 2;
        System.out.println(a);

        System.out.println("\n\n");

        // Wypisz slowo hej 10 razy na konsoli

        // petle for
        // budowa:             start                                       koniec                                       i++/i--
        // slowo for(deklaracja zmiennej iterujacej; warunek ktory musi byc spelniony aby wejsc do petli; instrukcja co sie dzieje ze zmienna iterującą)
        for (int i = 0; i < 10; i++) {
            System.out.print("Hej "); // funkcjonalnosc
        }

        System.out.println("\n");

        // while

        int x = 0;

        while (x < 10) {
            System.out.print("Hej "); // funkcjonalnosc

            x++;
        }

        System.out.println("\n");

        // do-while
        int z = 0;

        do {
            System.out.print("Hej ");

            z++;
        } while (z < 10);
        System.out.println("\n");


        // Stworzc 3 petle for i while oraz do-while, niech wypisza jakis napis na konsoli 20 razy
        for (int i = 0; i < 20; i++) {
            System.out.print("lol ");
        }
        System.out.println("\n");

        int sa = 0;
        while (sa < 20) {
            System.out.print("lol ");
            sa++;
        }
        System.out.println("\n");

        int xa = 0;
        do {
            System.out.print("lol ");
            xa++;
        } while (xa < 20);


        System.out.println("\n");


        // Zadeklaruj petle ktora wypisze liczby na konsoli od 1 do 20
        for (int i = 1; i <= 20; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\n");

        // Wypisz na konsoli liczby od 1 do 20, ale oddzielone przecinkami

        for (int i = 1; i <= 20; i++) {
            // jezeli i == 20
            // to wyswietlamy i bez przecinka
            // jesli nie
            // to wyswietlamy i z przecinkiem
            if (i == 20) {
                System.out.print(i);
            } else {
                System.out.print(i + ", ");
            }
        }

        System.out.println("\n");

        // Za pomocą pętli while, wypisz liczby od 1 do 10, dla kazdej liczby powyzej 5
        // dodaj napis'duża liczba'
        // 1 2 3 4 5 6 duza liczba 7 duza liczba 8 duz....
        int zad1 = 1;
        while (zad1 <= 10) {
            if (zad1 > 5) {
                System.out.print(zad1 + " duza liczba ");
            } else {
                System.out.print(zad1 + " ");
            }

            zad1++;
        }
        System.out.println("\n");

        // Wypisz wszystkie liczby parzyste z zakresu 1-30
        for (int i = 1; i <= 30; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println("\n");

        // Wypisz wszystkie liczby nieparzyste z zakresu 15-110
        for (int i = 15; i <= 110; i++){
            if (i %2 != 0){
                System.out.print(i+ " ");
            }
        }
        System.out.println("\n");

        // Napisz program który wyswietli liczby podzielne przez 3 z zakresu 14-38
        for (int i = 14; i<=38; i++){
            if (i %3 == 0){
                System.out.print(i + " ");
            }

        }
        System.out.println("\n");


        // Wypisz liczby od 40 do 3 w dół
        for (int i = 40; i>=3; i--){
            System.out.print(i + " ");
        }
        System.out.println("\n");



        // * TODO Scanner
        //  Napisz program, który wypisuje liczby od n do 50 gdzie n jest
        // wartoscia podana przez usera, które są nieparzyste.

            Scanner skan = new Scanner(System.in);
            System.out.println("Podaj liczbe n: ");

            Integer liczbaN = skan.nextInt();


        for (int i=liczbaN; i<=50; i++){
            if (i%2 != 0){
                System.out.print(i + " ");
            }
        }
            System.out.println("\n");

        // Nastepny temat: Tablice czyli kontenery danych
        // 1. Przypisanie elementow na poszczegolny indeks
        // 2. Stworzenie tablicy wraz z przypisaniem elementow w {}
        // 3. Przeiterowanie po calej tablicy (moze byc wyswietlenie zawartosci tablicy na konsoli) za pomoca petli for oraz for-each
        // 4. Klasa Arrays z wykorzystaniem metod sort oraz toString



    }
}
