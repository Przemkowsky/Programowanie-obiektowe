class Mag extends Postac {
    private int mana;

    public Mag(String nazwa, int zdrowie, int mana) {
        super(nazwa, zdrowie);
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public void rzucCzar(String... cele) {
        StringBuilder sb = new StringBuilder();
        sb.append("[Mag] ").append(getNazwa()).append(" rzuca czar na: ");
        for (int i = 0; i < cele.length; i++) {
            sb.append(cele[i]);
            if (i < cele.length - 1) {
                sb.append(", ");
            }
        }
        System.out.println(sb.toString());
    }
}