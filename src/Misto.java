public class Misto {
    private String nazev;
    private String kontinent;
    private int predpokladnaDelkaPobytu;


    public Misto(String nazev, String kontinent, int predpokladnaDelkaPobytu) {
        this.nazev = nazev;
        this.kontinent = kontinent;
        this.predpokladnaDelkaPobytu = predpokladnaDelkaPobytu;
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public String getKontinent() {
        return kontinent;
    }

    public void setKontinent(String kontinent) {
        this.kontinent = kontinent;
    }

    public int getPredpokladnaDelkaPobytu() {
        return predpokladnaDelkaPobytu;
    }

    public void setPredpokladnaDelkaPobytu(int predpokladnaDelkaPobytu) {
        this.predpokladnaDelkaPobytu = predpokladnaDelkaPobytu;
    }

    public String outputDoSouboru(){
        return nazev+", "+kontinent+", "+predpokladnaDelkaPobytu;
    }

    @Override
    public String toString() {
        return "Nazev : " + nazev +
                "| Kontinent : " + kontinent +
                "| Predpokladna Delka Pobytu (DAYS) : " + predpokladnaDelkaPobytu;
    }
}
