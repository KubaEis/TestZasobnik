public class ZasobnikMist {
    private int top = -1;
    private int kapacita = 12;

    Misto[] zasobnikMist = new Misto[kapacita];

    public ZasobnikMist(){}

    public void vlozMisto(Misto misto) {
        if (top >= kapacita-1){System.out.println("Seznam je plny.");return;}
        top++;
        zasobnikMist[top] = misto;
        System.out.println("Node[DATA{" + misto.toString() + "}] byl pridan.");
    }

    public void vyjmiNaRade(){
        if (top <= -1){System.out.println("Seznam je prazdny.");return;}
        System.out.println("Node[DATA{" + zasobnikMist[top].toString() + "}] byl realizovan.");
        zasobnikMist[top] = null;
        top--;
    }

    public void nakoukniNaDalsi(){
        if (top <= -1){System.out.println("Seznam je prazdny.");return;}
        System.out.println("Top Node[DATA{" + zasobnikMist[top].toString() + "}]");
    }

    public void vypisSeznam(){
        if (top <= -1){System.out.println("Seznam je prazdny.");return;}
        for (int i = top; i >= 0; i--) {
            System.out.println("Node[DATA{" + zasobnikMist[i].toString() + "}]");
        }
    }

    public int proumernaDelkaPobytu(){
        if (top <= -1){System.out.println("Seznam je prazdny.");return 0;}
        int soucet = 0;
        int pocet = 0;
        for (int i = top; i >= 0; i--) {
            soucet += zasobnikMist[i].getPredpokladnaDelkaPobytu();
            pocet++;
        }
        return soucet/pocet;
    }

    public int getTop() {
        return top;
    }

    public int getKapacita() {
        return kapacita;
    }

    public Misto[] getZasobnikMist() {
        return zasobnikMist;
    }
}
