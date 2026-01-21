package zmienne;

public class Main {
    public static void main(String[] args) {
        //https://javastart.pl/baza-wiedzy/java-podstawy-jezyka/typy-danych#liczby-ca%C5%82kowite typy danych


        // sout - skrot na System.out.println

        // println - przechodzi do kolejnego wiersza wyswietlajac wiersz na konsoli
        System.out.println("Hello world!");
        System.out.println("Hello world!");
        System.out.println("Hello world!");

        System.out.println();

        // print - nie przechodzi do nastepnego wiersza, wyswietla wiersz w jednym wierszu
        System.out.print("Hello world!");
        System.out.print("Hello world!");
        System.out.print("Hello world!");


        System.out.println();


        // <- komentarz wierszowy


        /*
        weqwe dupa12312312 tutaj jest informacja o komentarz
        qweqweqw     <- komentarz blokowy
        eqweqweq
         */

        System.out.println();


        // znak specjalny \n - enter
        System.out.println("Ala m\na kota");


        // znak specjalny \s - spacja
        System.out.println("Ala m\sa kota");

        // znak specjalny \t - tabulator
        System.out.println("Ala m\ta kota");

        System.out.println();

        /*
        zmienne to typy danych ktore przechowywuja pewne wartosci
        nazwy zmiennych piszemy z malej litery, jesli nazwa jest dwuczlonowa to uzywamy camel caseow (wielka litera kolejnego czlonu nazwy
        !!! NAZWY ZMIENNYCH NIE MOGA SIE POWTARZAC !!!
        budowa zmiennej:
        typZmiennej nazwaZmiennej = wartosc;
         */

        // String -> jest to zmienna ktora przechowywuje lancuch znakow w " "
        String tekstWiersza = "Krystian ma dzisiaj pierwsze zajecia", tekst = "elo123";
        System.out.println("Pierwsza zmienna stringowa: " + tekstWiersza);

        // to nie jest deklaracja nowej zmiennej, to jest przypisanie nowej wartosci do juz istniejacej zmiennej
        tekstWiersza = "Patryk uczy krystiana";
        System.out.println("Zmienna string po przypisaniu nowej wartosci: " + tekstWiersza);

        System.out.println();


        // int - liczby calkowite -   ... -3  -2  -1  0  1  2 3 ...\
        // Zakresy zmiennych: https://javastart.pl/baza-wiedzy/java-podstawy-jezyka/typy-danych#liczby-ca%C5%82kowite
        int liczbaCalkowita = 9, l1 = 50;
        System.out.println("Druga zmienna intowa: " + liczbaCalkowita);

        liczbaCalkowita = 50;
        System.out.println("Zmienna int po przypisaniu nowej wartosci: " + liczbaCalkowita);

        System.out.println();

        // double - liczby rzeczywiste -   ... -3.15   -2.11  -1.7456372153467153761  0.0  1.372 2.5485 3.4342856
        double liczbaRzeczywista = 3.14;
        System.out.println("Trzecia zmienna double: " + liczbaRzeczywista);

        System.out.println();

        // zmienna typu boolean - zwraca tylko dwie wartosci true/false
        boolean przekaznik = true;
        System.out.println("Czwarta zmienna boolean: " + przekaznik);

        System.out.println();

        // zmienna typu char - przechowywuje tylko pojedynczy znak zadeklarowany w apostrofach ' '
        char znak = '!', znak1 = '&', znak3 = '.';
        System.out.println("Piata zmienna char: " + znak);

        // * W momencie laczenia dwoch znakow czyli zmiennych typu char
        // otrzymujemy kod ascii decimal value
        System.out.println(znak + znak1);


        // Zadeklaruj zmienne ktore poznales i wypisz je na konsoli
        // nastepnie przypisz do niej inna wartosc i znowu ja wypisz na konsoli

        String tekstJeden = "Dzisiaj jest dziewiąty października";
        System.out.println("Moja pierwsza zmienna: " + tekstJeden);

        System.out.println();

        int a = 123;
        System.out.println("Moja druga zmienna: " + a);

        System.out.println();

        double as = 32.12323;
        System.out.println("Moja trzecia zmeinna: " + as);

        System.out.println();

        boolean komodo = false;
        System.out.println("Moja czwarta zmienna: " + komodo);

        System.out.println();

        char walen = 'w';
        System.out.println("Moja piata zmienna: " + 'w');

        System.out.println();

        tekstJeden = "Jutro jest 10 października";
        System.out.println("Moja pierwsza zmienna po zmianie: " + tekstJeden);

        System.out.println();

        a = 23;
        System.out.println("Moja druga zmienna po zmianie: " + a);

        System.out.println();

        as = 4.4560956089748059;
        System.out.println("Moja trzecia zmienna po zmianie: " + as);

        System.out.println();

        komodo = true;
        System.out.println("Moja czwarta zmienna po zmianie: " + komodo);

        System.out.println();

        walen = 'o';
        System.out.println("Moja piąta zmienna po zmianie: " + walen);

        // Zadanie domowe
        // 1. Zadeklaruj dwie zmienne stringowe imie i nazwisko oraz jedna zmienna int ktora bedzie przechowywac wiek
        // Stworz ladny output ktory wykorzysta powyzsze zmienne i wypisze mi np taki tekst:
        // Mam na imie <wartosc zmiennej stringowej> i moje nazwisko to <wartosc zmiennej stringowej>
        // oraz mam <wartosc zmiennej intowej> lat.
        //
        // * Mile widzane wlasne polaczenia zmiennych
        // oraz wytworzenie podobnych komunikatow opierajacych sie na polaczeniu zmiennych :)

        String imieJeden = "Krystian", nazwiskoJeden = "Mania",
                imieDwa = "Marcin", nazwiskoDwa = "Łowicz";

        int wiekJeden = 17, wiekdwa = 32;
        double sredniaPierwsza = 3.55, sredniaDruga = 4.2;

        System.out.println();
        System.out.println("zadanie 1");
        System.out.println("Mam na imię " +imieJeden +" i moje nazwisko to " +nazwiskoJeden + " oraz mój wiek to " + wiekJeden + " lat.");
        System.out.println();
        System.out.println("Mój znajomy ma na imię " + imieDwa + " i jego nazwisko to " + nazwiskoDwa + " oraz jego wiek to " +wiekdwa + " lat.");
        System.out.println();
        System.out.println("Średnia " + imieDwa + " wynosi " + sredniaPierwsza + " za to średnia " + imieJeden + " jest wyższa i wynosi " + sredniaDruga + znak);
        System.out.println();
        System.out.print("Średnia " + imieDwa + " wynosi " + sredniaPierwsza + " za to średnia " + imieJeden + " jest wyższa i wynosi " + sredniaDruga + znak);
        System.out.print(" Jest tak dlatego, że " + tekstWiersza +znak3);
        System.out.println();

        // 2 Zadeklaruj dwie zmienne typu double i wykonaj działania za pomoca operatorów:
        // +, -, *, /
        double liczba3 = 45.3454835834348534, liczba4 = 32.12923923924934;
        double suma = liczba3+liczba4, roznica = liczba3-liczba4;
        // Pytanie dlaczego gdy chcialem dodac jeszce "wynik dodawania to" wynikiem bylo przepisanie liczb w dlaszej kolejnosci???
        System.out.println();
        System.out.println("zadanie 2");
        System.out.println("wynik dodawania to " + suma);
        System.out.println();
        System.out.println("wynik odejmowania to: " + roznica); //przy dodaniu opisu wyskakuje blad ze pierwsza zmienna string a druga double
        System.out.println();
        System.out.println("wynik mnożenia to: " + (liczba3*liczba4));
        System.out.println();
        System.out.println("wynik dzielenia to: " + (liczba3/liczba4));

        // 3 przestowac operatory +,-,*,/ dla innych zmiennych
        // np pomiedzy doublem i Stringiem, Stringiem i booleanem, intem i doublem
        // i intem i booleanem
        // np. boolean+char lub string+int lub int+boolean lub double+char
        // jesli cos nie bedzie przechodzić przez nasz kompilator (co bedzie podkreslac na czerwono)
        // to musimy zakomentowac kod i napisac komentarz typu        // tu jest blad nie przejdzie
        // przyklad:
        // boolean x = true;
        // char y = '!'
        // System.out.println(x+y) // tu jest blad nie przejdzie
        String liczbaTestowa = "23";
        System.out.println();
        System.out.println("zadanie 3");
        System.out.println("Połączenie String i double");
        System.out.println(liczbaTestowa+liczba3);  // to samo co w zadniu drugim nie wykonuje dzialania tylko przepisuje
        //System.out.println(liczbaTestowa-liczba3); tutaj jest blad
        //System.out.println(liczbaTestowa*liczba3); tutaj jest blad
        //System.out.println(liczbaTestowa/liczba3); tutaj jest blad
        System.out.println();
        System.out.println("polaczenie string i boolean");
        System.out.println(tekstWiersza+komodo);
        //System.out.println(tekstWiersza-komodo); blad
        //System.out.println(tekstWiersza*komodo); blad
        //System.out.println(tekstWiersza/komodo); blad
        System.out.println();
        System.out.println("polaczenie int i double");
        System.out.println(wiekJeden+liczba3);
        System.out.println(wiekJeden-liczba3);
        System.out.println(wiekJeden*liczba3);
        System.out.println(wiekJeden/liczba3);
        System.out.println();
        System.out.println("polaczenie int i boolean");
        //System.out.println(wiekJeden+komodo); blad
        //System.out.println(wiekJeden-komodo); blad
        //System.out.println(wiekJeden*komodo); blad
        //System.out.println(wiekJeden/komodo); blad
        System.out.println("błędy");
        System.out.println();
        System.out.println("polaczenie boolean i char");
        //System.out.println(komodo+walen); blad
        //System.out.println(komodo-walen); blad
        //System.out.println(komodo*walen); blad
        //System.out.println(komodo/walen); blad
        System.out.println("błędy");
        System.out.println();
        System.out.println("polaczenie String i int");
        System.out.println(tekstWiersza+ wiekJeden);
        //System.out.println(tekstWiersza-wiekJeden); blad
        //System.out.println(tekstWiersza*wiekJeden); blad
        //System.out.println(tekstWiersza/wiekJeden); blad podobnie jak z double
        System.out.println();
        System.out.println("polaczenie double i char");
        System.out.println(liczba4+walen);
        System.out.println(liczba4-walen);
        System.out.println(liczba4*walen);
        System.out.println(liczba4/walen);

        System.out.println();


        int x = 5;
        System.out.println("X: " + x);

        // zwiekszenie zmiennej poprzez przypisanie tej samej wartosci + 3
        x = x + 3;
        System.out.println("X: " + x);

        // zwiekszenie aktualnej wartosci zmiennej o 2
        x += 2;
        System.out.println("X: " + x);

        // zmieniejszenie aktualnej wartosci o 5
        x -= 5;
        System.out.println("X: " + x);


        //   *=     /=
        x *= 4;
        System.out.println("X:" + x);
        // przemnozenie aktualnej wartosci o 4
        x /= 5;
        System.out.println("X: " + x);
        // podzielenie aktualnej wartsoci o 5





    }
}