
import java.util.Scanner;
import java.util.InputMismatchException;

public class wiek {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int wiek = -1;

        while (true) {
            try {
                System.out.print("Podaj wiek: ");
                wiek = scanner.nextInt();

                if (wiek < 0 || wiek > 130) {
                    throw new IllegalArgumentException(
                            "Wiek musi być w przedziale od 0 do 130!"
                    );
                }

                break; // Poprawny wiek - koniec pętli

            } catch (InputMismatchException e) {
                System.out.println("Błąd! Wpisz liczbę całkowitą.");
                scanner.nextLine(); // Usunięcie błędnych danych

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Twój wiek: " + wiek);
        scanner.close();
    }
}
