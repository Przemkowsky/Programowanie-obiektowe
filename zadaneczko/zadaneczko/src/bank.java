
class NiewystarczajaceSrodkiException extends Exception {
    public NiewystarczajaceSrodkiException(String komunikat) {
        super(komunikat);
    }
}

class KontoBankowe {
    private double saldo;

    public KontoBankowe(double saldo) {
        this.saldo = saldo;
    }

    public void wyplac(double kwota)
            throws NiewystarczajaceSrodkiException {

        if (kwota > saldo) {
            throw new NiewystarczajaceSrodkiException(
                    "Brak wystarczających środków na koncie!"
            );
        }

        saldo -= kwota;
        System.out.println("Wypłacono: " + kwota);
    }

    public double getSaldo() {
        return saldo;
    }
}

public class bank {
    public static void main(String[] args) {
        KontoBankowe konto = new KontoBankowe(500);

        try {
            konto.wyplac(700);
        } catch (NiewystarczajaceSrodkiException e) {
            System.out.println("Błąd: " + e.getMessage());
        }

        System.out.println("Aktualne saldo: " + konto.getSaldo());
    }
}
