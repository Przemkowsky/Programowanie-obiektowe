public class Postac {
    private String nazwa;
    private int zdrowie;

    public Postac(String nazwa, int zdrowie) {
        this.nazwa = nazwa;
        setZdrowie(zdrowie);
    }

    public void setZdrowie(int zdrowie) {
        if (zdrowie > 0) {
            this.zdrowie = zdrowie;
        }
        else {
            IO.println("Zdrowie nie może być mniejsze od 0!");
        }
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public int getZdrowie() {
        return zdrowie;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void przedstawSie() {
        IO.println("Cześć, jestem " + getNazwa());
    }
}