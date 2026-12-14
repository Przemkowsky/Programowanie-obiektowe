
class BazaDanychSim {

    public void polacz() {
        System.out.println("Otwieranie połączenia z bazą danych...");
    }

    public void pobierzDane(int id) throws RuntimeException {
        polacz();

        try {
            if (id <= 0) {
                throw new RuntimeException(
                        "Nieprawidłowe ID rekordu!"
                );
            }

            System.out.println("Pobieranie danych o ID " + id + "...");

        } finally {
            System.out.println(
                    "Zamykanie połączenia z bazą danych (sprzątanie zasobów)."
            );
        }
    }
}

public class BazaDanych {
    public static void main(String[] args) {
        BazaDanychSim baza = new BazaDanychSim();

        // Poprawne ID
        try {
            baza.pobierzDane(10);
        } catch (RuntimeException e) {
            System.out.println("Błąd: " + e.getMessage());
        }

        System.out.println();

        // Błędne ID
        try {
            baza.pobierzDane(-5);
        } catch (RuntimeException e) {
            System.out.println("Błąd: " + e.getMessage());
        }
    }
}
