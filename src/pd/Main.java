package pd;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // TODO: Praca domowa - nauczyc sie instrukcji warunkowej
        // Nastepny temat ktory bedziemy robic to petle: for, while, do while, while(true) - mile widziana moze jakas krotka notatka (?)
        // Znalezc oraz zaimpelmentowac konstrukcje switch(case)

        // 8 sprawdz czy mozna zbudowac trojkat z trzech dostepnych odcinkow
        System.out.println("\n");
        int bok1 = 7, bok2 = 8, bok3 = 11;
        int suma12 = (bok1 + bok2), suma23 = (bok2 + bok3), suma13 = (bok1 + bok3);
        if (bok1 > bok2 && bok1 > bok3 && suma23 > bok1) {
            System.out.println("Najdluzszy ma dlugosc " + bok1 + " i z dostepnych bokow mozna zbudowac trojakt.");
        } else if (bok2 > bok1 && bok2 > bok3 && suma13 > bok2) {
            System.out.println("Najdluzszy bok ma dlugosc " + bok2 + " i z dostepnych bokow mozna zbudowac trojkat.");
        } else if (bok3 > bok1 && bok3 > bok2 && suma12 > bok3) {
            System.out.println("Najdluzszy bok ma dlugosc " + bok3 + " i z dostepnych bokow mozna zbudowac trojakt.");
        } else {
            System.out.println("Nie mozna zbudowac trojakta z dostepnych bokow.");
        }

        //9 sprawdz czy liczba jest podzielna przez 3 i 6
        System.out.println("\n");
        int podzielna36 = 40;
        if (podzielna36 % 3 == 0 && podzielna36 % 6 == 0) {
            System.out.println(podzielna36 + " jest podzielna przez 3 i jest podzielna przez 6.");
        } else if (podzielna36 % 3 != 0 && podzielna36 % 6 == 0) { //bez sensu bo jak jest podzielna przez 6 to jest podzilena przez 3
            System.out.println(podzielna36 + " jest podzielna przez 6 ale nie jest podzilena przez 3");
        } else if (podzielna36 % 3 == 0 && podzielna36 % 6 != 0) {
            System.out.println(podzielna36 + " jes podzielna przez 3 ale nie jest podzielna przez 6.");
        } else {
            System.out.println(podzielna36 + " nie jest podzielna przez 3 i 6.");
        }
        System.out.println("\n");

        //10 Sprawdz czy podany rok jest rokiem przestepnym
        int rok1 = 1992;
        if (rok1 % 4 == 0) {
            System.out.println(rok1 + " jest rokiem przestepnym.");
        } else {
            System.out.println(rok1 + " nie jest rokiem przestepnym.");
        }
        System.out.println("\n");

        //11 Sprawdz do jakiej z 3 grup wiekowych nalezysz dziecko (0,18), wiekprodukcyjny <18,65), reszta to emerytura
        int wiek1 = 13;
        if (wiek1 > 0 && wiek1 < 18) {
            System.out.println("jestes dzieckiem");
        } else if (wiek1 >= 18 && wiek1 < 65) {
            System.out.println("jestes w wieku produkcyjnym");
        } else {
            System.out.println("jestes na emeryturze");
        }
        System.out.println("\n");

        //12 sprawdz czy jestes pelnoletni
        boolean pelnoletnosc = true, niepelnoletnosc = false;
        char wykrzyknik = '!';
        if (wiek1 >= 18) {
            System.out.println(pelnoletnosc + " jestes pelnoletni" + wykrzyknik);
        } else {
            System.out.println(niepelnoletnosc + " jestes niepelnoletni" + wykrzyknik);
        }
        System.out.println("\n");

        //13 Sprawdz jaka wysokosc stypendium ci przysluguje w zaleznosci do sredniej
        // (0,4) = 0, <4.0,4.80> = 300, (4.8+,6.0) = 700
        double sredniaocen = 5.22;
        int styp1 = 0, styp2 = 300, styp3 = 700;
        if (sredniaocen > 0 && sredniaocen < 4.0) {
            System.out.println("twoja srednia to " + sredniaocen + " przysluguje ci stypendium w wysokości " + styp1 + " zl" + wykrzyknik);
        } else if (sredniaocen >= 4.0 && sredniaocen <= 4.8) {
            System.out.println("twoja srednia to " + sredniaocen + " przysluguje ci stypendium w wysokości " + styp2 + " zl" + wykrzyknik);
        } else if (sredniaocen > 4.8 && sredniaocen < 6) {
            System.out.println("twoja srednia to " + sredniaocen + " przysluguje ci stypendium w wysokości " + styp3 + " zl" + wykrzyknik);
        } else {
            System.out.println("Podales nieprawidlowa srednia" + wykrzyknik);
        }
        System.out.println("\n");

        //zrob jeszcze jakis przyklad z lub

        // Konstrukcja switch case

        //switch (zmienna) {
        //  case staleWyrazenie:
        //    instrukcja;
        //    break;
        //  case staleWyrazenie2:
        //    instrukcja2;
        //    break;
        //  default:
        //    instrukcja3;
        //}
        // operator "break" konczy funkcje gdy podamy dany case w innym przypadku wyswietlalaby sie reszta casow ktore są poniżej

        //zad 14
        int dzienTygodnia = 5;
        System.out.println("Podaj dzien tygodnia");

        switch (dzienTygodnia) {
            case 1:
                System.out.println("Poniedzialek");
                break;
            case 2:
                System.out.println("Wtorek");
                break;
            case 3:
                System.out.println("Środa");
                break;
            case 4:
                System.out.println("Czwartek");
                break;
            case 5:
                System.out.println("Piątek");
                break;
            case 6:
                System.out.println("Sobota");
                break;
            case 7:
                System.out.println("Niedziela");
                break;
            default:
                System.out.println("Niepoprawny dzien tygodnia");


        }
        System.out.println("\n");

        //zamiast yzywac funckji break mozesz uzyc konstruckcji
        // switch (zmienna){
        // case 1 -> "wartosc1";
        // case 2 -> "wartosc2";
        // default -> "wartosc domyslna";
        //};


        //15 zadanie przyporzadkuj numer miesiaca do jego nazwy
        int numerMiesiac = 9;
        String nazwaMiesiac;

        nazwaMiesiac = switch (numerMiesiac) {
            case 1 -> "Styczen";
            case 2 -> "Luty";
            case 3 -> "Marzec";
            case 4 -> "Kwiecien";
            case 5 -> "Maj";
            case 6 -> "Czerwiec";
            case 7 -> "Lipiec";
            case 8 -> "Sierpien";
            case 9 -> "Wrzesien";
            case 10 -> "Pazdziernik";
            case 11 -> "Listopad";
            case 12 -> "Grudzien";
            default -> "Podales nieprawidlowy numer miesiaca";


        };
        System.out.println("Twoj mieisac to: " + nazwaMiesiac);
        System.out.println("\n");

        //16 zrob switch case dla stopni wojskowych
        int numerStopnia = 4;
        String nazwaStopnia;

        nazwaStopnia = switch (numerStopnia) {
            case 1 -> "Szeregowy";
            case 2 -> "Kapral";
            case 3 -> "Plutonowy";
            case 4 -> "Sierżant";
            case 5 -> "Chorąży";
            case 6 -> "Porucznik";
            case 7 -> "Kapitan";
            case 8 -> "Major";
            case 9 -> "Pułkownik";
            case 10 -> "Generał";
            case 11 -> "Marszałek";
            default -> "Numer poza skala";
        };
        System.out.println("Twój stopień to: " + nazwaStopnia);
        System.out.println("\n");

        //17 utworz case np jestes w grupie 1 szej masz zajecia od 13 do 15 itd
        int numerGrupy = 8;
        String godzinyZajec;

        godzinyZajec = switch (numerGrupy) {
            case 1 -> "Twoje zajęcia odbywają sie od 7 do 9";
            case 2 -> "Twoje zajecia odywaja się od 9 do 11";
            case 3 -> "Twoje zajecia odywaja się od 11 do 13";
            case 4 -> "Twoje zajecia odywaja się od 13 do 15";
            case 5 -> "Twoje zajecia odywaja się od 15 do 17";
            case 6 -> "Twoje zajecia odywaja się od 17 do 19";
            default -> "Nie nazlezysz do zadnej z grup";
        };
        System.out.println(godzinyZajec);
        System.out.println("\n");

        //18 przypisuj pore roku w zależnosci od miesiaca
        String miesiac = "Pazdziernik1";
        String poraRoku;

        poraRoku = switch (miesiac) {
            case "Styczen", "Luty", "Grudzien" -> "Zima";
            case "Marzec", "Kwiecien", "Maj" -> "Wiosna";
            case "Czerwiec", "Lipiec", "Sierpien" -> "Lato";
            case "Wrzesien", "Pazdziernik", "Listopad" -> "Jesien";
            default -> "Nie poprawna nazwa miesiaca";
        };
        System.out.println(poraRoku);
        System.out.println("\n");

        // PRACA DOMOWA PO 3 GODZINIE KURSU
        // Scanner
        // Scanner notatki
        // 1. na poczatku importujesz go komenda import java.util.Scanner;
        // robisz to przed podaniem klasy czyli po package
        // 2. pozniej tworzysz skaner (tak jakbys tworzyl zmienna czyli nadajesz nazwe przypisujesz
        // po znaku przypisania piszesz nastepujaca new Scanner(System.in);
        // 3. nastepnie dajesz souta w konsoli z tym co szukasz
        // 4. dalej podajsz klase String, Integer, Double zalezy ona od typu danych jakie masz skanowac oraz ja nazywasz
        // przypisujesz jej wartosc czyli nazwa jaka nadales skanerowi oraz nextInt();
        // to co jest po next zalezy od tego czego szukasz przykladowe: nextLine();, nextString();, nextDouble();
        // !!! uwazaj na dane jakie podajesz przy typie double wyskauje blad kiedy podajesz dane po kropce muszisz wtedy
        // podawc dane po przecinku lub wpisac nazwaskanera.useLocale(Locale.US);
        // !!! jesli mieszasz typy danych lepiej uzyj nazwaSkanera.nextLine();

        //19. stworz kod gdzie pobirzesz za pomoca skanera 3 liczby i obliczysz ich sume
//        Scanner zad12 = new Scanner(System.in);
//            zad12.useLocale(Locale.US);
//
//            System.out.println("podaj pierwsza liczbe: ");
//            double pierwsza = zad12.nextDouble();
//            System.out.println("podaj druga liczbe: ");
//            double druga = zad12.nextDouble();
//            System.out.println("podaj trzecia liczbe: ");
//            double trzecia = zad12.nextDouble();
//            double suma = pierwsza+druga+trzecia;
//            System.out.println("wynik sumowania to: " + suma);
//        System.out.println("\n");

        //20. przerob zadanie 18 z podaniem miesiaca i przypisaniem mu pory roku powtorz 3 razy
//        Scanner miesiacscc = new Scanner(System.in);
//        String poraRoku1, miesiac1;
//
//        for (int i = 1; i<= 3; i++) {
//            System.out.println("Podaj nazwe miesiaca (bez polskich znakow, pierwsza litera z duzej: ");
//            miesiac1 = miesiacscc.next();
//            poraRoku1 = switch (miesiac1) {
//                case "Styczen", "Luty", "Grudzien" -> "Zima";
//                case "Marzec", "Kwiecien", "Maj" -> "Wiosna";
//                case "Czerwiec", "Lipiec", "Sierpien" -> "Lato";
//                case "Wrzesien", "Pazdziernik", "Listopad" -> "Jesien";
//                default -> "Nie poprawna nazwa miesiaca";
//            };
//            System.out.println(poraRoku1);
//        }
//        System.out.println("\n");


        //21. stworz wykaz jakie stypednium tobie przypisuje w zaleznosci od sredniej ktora pobiezrzesz ze skanera
        // cala sekwencje powtorz 4 razy
        // <0- 4.2) - 0; [4.2, 4.5) - 100, [4.5, 5.1) - 300, [5.1, 5.99] - 600

//        Scanner srednias = new Scanner(System.in);
//        srednias.useLocale(Locale.US);
//        int styped1 = 0, styped2 = 100, styped3 = 300, styped4 = 600;
//
//        for (int i = 1; i <= 3; i++ ) {
//            System.out.println("Podaj swoja srednia: ");
//            double sredniaocens = srednias.nextDouble();
//            if (sredniaocens >= 0 && sredniaocens < 4.2){
//                System.out.println("Wysokosc twojego stypednium to: " +styped1 + " dla sredniej: " + sredniaocens);
//            } else if (sredniaocens >= 4.2 && sredniaocens < 4.5) {
//                System.out.println("Wysokosc twojego stypednium to: " +styped2 + " dla sredniej: " + sredniaocens);
//            } else if (sredniaocens >= 4.5 && sredniaocens < 5.1) {
//                System.out.println("Wysokosc twojego stypednium to: " +styped3 + " dla sredniej: " + sredniaocens);
//            } else if (sredniaocens >= 5.1 && sredniaocens < 5.99) {
//                System.out.println("Wysokosc twojego stypednium to: " +styped4 + " dla sredniej: " + sredniaocens);
//            } else {
//                System.out.println("Podales bledna srednia!");
//            }
//        }
//        System.out.println("\n");

        //22. sprawdz czy podany rok jest rokiem przestepnym ktory pobierzesz z skanera zrob to za pomoca petli for
        // aby powtorzyc cala operacje 5 razy

//        Scanner przestepny = new Scanner(System.in);
//        int przestepny1 = przestepny.nextInt();

//        int i = 1;
//        while (i <= 5){
//            System.out.println("Podaj rok: ");
//            if (przestepny1 %4 == 0){
//                System.out.println(przestepny1 + " jest przestepny");
//            }else {
//                System.out.println(przestepny1 + " nie jest przestepny");
//            }
//            i++;
//        }
//        System.out.println("\n");
//
//        for (int i = 1; i <= 5; i++){
//            System.out.println("Podaj rok: ");
//            if (przestepny1 %4 == 0){
//                System.out.println(przestepny1 + " jest przestepny.");
//            }else {
//                System.out.println(przestepny1 + " nie jest przestepny");
//            }
//        };
//

        //23. utworz ptele ktora wypisze liczby z przedzialu okreslonego liczba poczatkowa i liczba koncpwa
        // ktora pobiezresz ze skanera zmniejszajace sie od 3
//
//        Scanner zad23s = new Scanner(System.in);
//        System.out.println("podaj liczbe poczatkowa");
//        int zad23 = zad23s.nextInt();
//        System.out.println("podaj liczbe koncowa");
//        int zad232 = zad23s.nextInt();
//
//
//        for (int i = zad23; i >= zad232; i -= 3 ){
//            System.out.print(i + " ");
//        };
//        System.out.println("\n");

        // 24 wypisz liczby podzilene przez 3 lub 5 do n ktory przypiszesz ze skanera nie wypisuj liczb ktore jednoczesnie
        // sa podzielne przez 3 i 5
//        Scanner zad24 = new Scanner(System.in);
//        System.out.println("Podaj liczbe n");
//        int podz3i5 = zad24.nextInt();
//
//        for (int i = 1; i <= podz3i5; i++){
//            if (i % 3 == 0 && i % 5 == 0) {
//                continue; // opuszcza te dane z if
//            } else if (i % 3 == 0 || i % 5 == 0) {
//                System.out.print(i + ",");
//            } else if (i == podz3i5) {
//                System.out.println(i + " ");
//            }
//        };


        //25 policz ile dany wyarz ma w sobie literek A wez go ze skanera ???????
//        Scanner liczydloliterek = new Scanner(System.in);
//        System.out.println("podaj wyrazenie (tylko male litery)");
//        String wyraz = liczydloliterek.next();
//        int licznik = 0;
//        char litera = 'a';
//
//        for (int i = 0; i < wyraz.length(); i++){
//            if (wyraz.charAt(i) == litera){
//            licznik++;
//            }
//
//        };
//        System.out.println(System.out.println("wyraz zawiera w sobie tyle: " + licznik + " literek " + litera););
//        System.out.println("\n");

        //26 zapisz kod z zadania 25 za pomoca petli while
//        System.out.println("podaj wyrazenie (tylko male litery)");
//        String wyraz = liczydloliterek.next();
//        int licznik = 0;
//        char litera1 = 'a';
//
//        int zad26 = 0;
//        while (zad26 < wyraz.length()){
//            if (wyraz.charAt(zad26) == litera1){
//            licznik++;
//            };
//            zad26++;
//        };
//        System.out.println("wyraz zawiera w sobie tyle: " + licznik + " literek " + litera1);
//        System.out.println("\n");

        // 27 sprawdz czy liczba jest liczba pierwsza tzn dzieli sie tylko przez jeden i przez siebie pobierz liczbe ze
        // skanera sprawdz od 2 do potegi kwadratowje czyli 4
//        Scanner liczbapierwsza = new Scanner(System.in);
//        System.out.println("podaj liczbe");
//        int liczbapierwsza1 = liczbapierwsza.nextInt();
//        boolean jestPierwsza = true;
//
//
//        if (liczbapierwsza1 < 1){
//            jestPierwsza = false;
//        }else {
//            int zad27 = 2;
//            while ((zad27*zad27) <= liczbapierwsza1 ){ // nie do konca rozumiem czemu bo do 4 kazda liczba jest loiczba pierwsza
//                if (liczbapierwsza1 % zad27 == 0) {
//                    jestPierwsza = false;
//                    break;   // przerywa funckje gdy zosatnie znaleziony dzielnik
//
//                }
//                zad27++;
//            }
//        };
//
//        if (jestPierwsza == true){
//            System.out.println(liczbapierwsza1 + " jest liczba pierwsza");
//        }else {
//            System.out.println(liczbapierwsza1 + " nie jest liczba pierwsza");
//        }
//        System.out.println("\n");

        //28 sprawdz czy dany wyraz jest palindromem tzn czy brzmi tak samo zapisany do przodu jak i od tylu pobierz go ze skanera
//        Scanner zad28 = new Scanner(System.in);
//        System.out.println("podaj wyraz do zbadania");
//        String wyraz1 = zad28.next();
//
//        String wyraz2 = new StringBuilder(wyraz1).reverse().toString();
//        System.out.println(wyraz2);
//
//        if (wyraz1.equals(wyraz2)){
//            System.out.println("badany wyraz jest palindromem");
//        }else {
//            System.out.println("badany wyraz nie jest palindromem");
//        };
//        System.out.println("\n");
        //29 wyswietl liczby 2 do ptegi 10

        for (int i = 0; i <= 10; i++){
            int potegowanie = (int) Math.pow(2, i);
            System.out.print(potegowanie + " ");
        };
        System.out.println("\n");

        // 30 zrob tabliczke mnozenia od 1 do 10

        for (int i = 1; i <= 10; i++){
            for (int j = 1; j <=10; j++){
                if (j == 10 && i == 10){
                    System.out.print((i*j) + " ");
                }else {
                    System.out.print((i*j) + ", ");
                }

            }
        }
        System.out.println("\n");

        // 31 oblicz sume liczb podanej liczby
//        Scanner sumacyfr = new Scanner(System.in);
//        sumacyfr.useLocale(Locale.US);
//        System.out.println("podaj liczbe do obliczenia sumy jej cyfr");
//        String zad30 = sumacyfr.nextLine();
//        int zad301 = zad30.length();
//
//        for (int i = 1; i <= zad301; i++){
//            for (int j = 1; j <= i; j++){
//
//            }
//        }

        //32 zapisz ciag fibonaciego
        int n = 4, a = 0, b = 1, suma = 0;
        for (int i = 0; i < n; i++) {
            suma = a + b;
            a = b;
            b = suma;
        }

        System.out.println(suma);
        System.out.println("\n");





























    }
}
