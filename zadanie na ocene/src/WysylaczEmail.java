import java.util.Locale;

public class WysylaczEmail extends WysylaczWiadomosci {
    @Override
    public void wyslij(String... wiadomosci) {
        String[] doWyslania = new String[wiadomosci.length];
        for (int i = 0; i < wiadomosci.length; i++) {
            doWyslania[i] = "[EMAIL] " + wiadomosci[i].toUpperCase();
        }
        super.wyslij(doWyslania);
    }
}