public class WysylaczWiadomosci {
    public void wyslij(String... wiadomosci) {
        for (String i : wiadomosci) {
            IO.println("[Ogólny] " + i);
        }
    }
}