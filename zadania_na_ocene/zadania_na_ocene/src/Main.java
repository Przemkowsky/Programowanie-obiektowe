public class Main {
    public static void main(String[] args) {

        Uczen uczen = new Uczen("Szymon Chyliński");
        uczen.dodajOceny(1, 1, 2, 1);
        uczen.dodajOceny(1);
        System.out.println("Uczeń: " + uczen.getImie());
        System.out.println("Oceny: " + uczen.getOceny());
        System.out.println("Średnia: " + uczen.obliczSrednia());

        WysylaczWiadomosci wysylacz = new WysylaczEmail();
        wysylacz.wyslij("Ej", "pożycz mi 10tyś zł", "dej", "teraz");

        Mag mag = new Mag("Ojciec", 10, 5);
        mag.przedstawSie();
        mag.rzucCzar("Chylińskeigo");
    }
}