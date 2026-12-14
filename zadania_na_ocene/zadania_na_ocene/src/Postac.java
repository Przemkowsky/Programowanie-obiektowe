class Postac {
    private String nazwa;
    private int zdrowie;

    public Postac(String nazwa, int zdrowie) {
        this.nazwa = nazwa;
        setZdrowie(zdrowie);
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public int getZdrowie() {
        return zdrowie;
    }

    public void setZdrowie(int zdrowie) {
        this.zdrowie = Math.max(0, zdrowie);
    }

    public void przedstawSie() {
        System.out.println("Jestem " + nazwa + ", mam " + zdrowie + " HP.");
    }
}