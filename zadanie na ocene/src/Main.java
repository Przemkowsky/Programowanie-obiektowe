void main() {
    // Zadanie 1
    IO.println("Zadanie 1");
    Uczen u1 = new Uczen("Adam");
    u1.setImie("Bartek");
    IO.println(u1.getImie());

    u1.dodajOceny(1, 6);
    IO.println(u1.getOceny());
    u1.obliczSrednia();


    // Zadanie 2
    IO.println("\n\nZadanie 2");
    WysylaczEmail w1 = new WysylaczEmail();
    w1.wyslij("Witam", "Siemka", "Cześć");


    // Zadanie 3
    IO.println("\n\nZadanie 3");
    Mag m1 = new Mag("Yennefer", 100, 50);
    m1.przedstawSie();
    m1.rzucCzar("Bazyliszek", "Strzyga", "Smok");
}