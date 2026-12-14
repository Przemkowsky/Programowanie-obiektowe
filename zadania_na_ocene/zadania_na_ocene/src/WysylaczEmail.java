class WysylaczEmail extends WysylaczWiadomosci {
    @Override
    public void wyslij(String... wiadomosci) {
        String[] przetworzone = new String[wiadomosci.length];
        for (int i = 0; i < wiadomosci.length; i++) {
            przetworzone[i] = "[EMAIL]: " + wiadomosci[i].toUpperCase();
        }
        super.wyslij(przetworzone);
    }
}