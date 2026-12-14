import java.util.ArrayList;
import java.util.List;

public class Uczen {
    private String imie;
    private List<Integer> oceny = new ArrayList<>();

    public Uczen(String imie) {
        this.imie = imie;
    }

    public List<Integer> getOceny() {
        return oceny;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public void dodajOceny(int... noweOceny) {
        for (int i : noweOceny) {
            oceny.add(i);
        }
    }

    public void obliczSrednia() {
        double suma = 0;
        for (int i : oceny) {
            suma += i;
        }

        IO.println("Średnia: " + suma / oceny.toArray().length);
    }
}