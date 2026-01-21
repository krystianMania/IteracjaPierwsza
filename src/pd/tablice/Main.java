package pd.tablice;

import java.util.*;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); //mozesz pisac liczby z kropka zamiast przecinka

        //1 Stworz tabelice liczb calkowityczh o rozmiarze 5 i wypelnij ja liczbami od 1 do 5 i wsywietl jej zawartosc

//        int[] tablica1 = new int[5];
//
//        for (int i = 0; i < 5; i++){
//            tablica1[i] = i + 1;
//        }
//
        /*
        Kiedy uzywasz petli foreach do iteracji po tablicy otrzymujesz kopie kazdego elementu a nie odwolanie do faktycznegoi elementu tablicy
        oznaczo to ze modeyfikowanie tej kopi nie zmieni oryginalenego elementu w tablicy

        W trradycyjnej petli for masz dostep do indeksu kazdego elementu tablicy co umozlwiea bezposrednie modyfikowanie elementow
        tablicy mozesz uzyc indeksu do odwoalanie sie bezposerednio do lementu i zmienic jego wartosc





         */



//
//        for (int element: tablica1) {
//            System.out.print(element+ " ");
//        }
//        System.out.println("\n");

        //2 stworz 2 tablice o tych samych rozmiarach dodaj odpowiadajace sobie elementu i wyniki pokaz w 3 tabeli

//        int[] tab1 = new int[5];
//        int[] tab2 = new int[5];
//        int[] tab3 = new int[5];
//
//
//        for (int i = 0; i < 5; i++){
//            tab1[i] = i+2;
//            tab2[i] = i+4;
//            tab3[i] = tab1[i] + tab2[i];
//        }
//
//        for (int element:tab3) {
//            System.out.print(element + " ");
//        }
//
//        System.out.println("\n");

        //3 napisz program ktory zamieni pierwszy z osatnim elementem tablicy

//        int[] tabzad3 = {6, 21, 32, 10};
//
//        if (tabzad3.length > 1) {
//            int pierwszyElement = tabzad3[0];
//            int ostatniElement = tabzad3[tabzad3.length - 1]; // (length - 1) wskazuje ostatni element tablicy bo tablice ineksujemy od 0 wiec nie moze byc samo length
//
//            tabzad3[0] = ostatniElement;
//            tabzad3[tabzad3.length - 1] = pierwszyElement;
//
//            for (int element : tabzad3) {
//                System.out.print(element + " ");
//            }
//        } else {
//            System.out.println("nie mozna zamienic danych tablica jest za mala");
//        }
//        System.out.println("\n");

        //4 stworz tablice ktora zwiera slowa nastpenie odwroc ich kolejnosc

        String[] tabzad4 = {"malboro", "chesterfield", "pall mall", "winston", "rothmans"};
//
//        for (int i = 0; i < (tabzad4.length - 1); i++) {
//            tabzad4[i] = new StringBuilder(tabzad4[i]).reverse().toString();
//        }
//
//        for (String element: tabzad4) {
//            System.out.print(element + " ");
//        }
//        System.out.println("\n");

        //5 napisz program ktory sprawdzi czy dana liczba wystepuje w tablicy

//        System.out.println("jaka liczbe chcesz sprawdzic");
//        int sprawdzana = scanner.nextInt();
//        int[] tabzad5 = new int[5];
//        int wystepuje = 0;
//
//        for (int i = 0; i < (tabzad5.length - 1); i++){
//            tabzad5[i] = i+1;
//        }
//
//        for (int element:tabzad5) {
//            if (element == sprawdzana){
//                wystepuje++;
//            }
//        }
//        System.out.println("Liczba " + sprawdzana + " wystepuje w naszej tablicy " + wystepuje + " razy");
//        System.out.println("\n");

        //6 wykorzystaj tabele z zadania 4 i uszereguj jej elelementy alfabetycznie
//
//        Arrays.sort(tabzad4);
//        for (String element: tabzad4) {
//            System.out.println(element);
//        }
//        System.out.println("\n");

        //7 usun duplikaty z tablicy i zastap ja unikalnymi danymi


//        int[] tabzad7 = new int[10];
//        Arrays.fill(tabzad7, 1,5,32);
//        Arrays.fill(tabzad7, 6,10,2);
//        Arrays.fill(tabzad7, 0,1,4);
//
//        HashSet<Integer> unikalneElementy = new HashSet<>();
//
//        for (int element: tabzad7) {
//            unikalneElementy.add(element);
//        }
//
//        int[] tablicaBezDuplikatow = new int[unikalneElementy.size()];
//        int index = 0;
//
//        for (int element:unikalneElementy) {
//            tablicaBezDuplikatow[index++]= element;
//        }
//
//        System.out.println(Arrays.toString(tablicaBezDuplikatow));
//        System.out.println("\n");






    }
}
