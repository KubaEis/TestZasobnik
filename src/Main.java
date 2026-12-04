void main() {
    Path soubor = Path.of("data","cesty.txt");
    if (Files.notExists(soubor)) {
        try {
            Files.createFile(soubor);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    Scanner sc = new Scanner(System.in);
    ZasobnikMist z = new ZasobnikMist();

    z.vlozMisto(new Misto("Amerika","Severni amerika",14));
    z.vlozMisto(new Misto("Brazilie","Jizni amerika",21));
    z.vlozMisto(new Misto("Norsko","Evropa",7));

    //z.vypisSeznam();

    boolean run = true;
    while(run){
        System.out.println("========== MENU ===========");
        System.out.println("1. Vloz misto");
        System.out.println("2. Realizuj cestu");
        System.out.println("3. Zobraz misto na rade");
        System.out.println("4. Vypis polozky seznamu");
        System.out.println("5. Spocti prumernou delku cesty");
        System.out.println("6. Uloz cesty do souboru");
        System.out.println("7. Konec");
        System.out.println("===========================");
        System.out.println("\nVyber: ");
        int choice = sc.nextInt();
        sc.nextLine();
        switch(choice){
            case 1:
                System.out.println("---------------------------");
                System.out.println("Vloz nové misto ->");
                System.out.println("Nazev:");
                String nazev = sc.nextLine();
                System.out.println("Kontinent:");
                String kontinent = sc.nextLine();
                System.out.println("Pocet dni:");
                int pocetDni = sc.nextInt();
                sc.nextLine();
                z.vlozMisto(new Misto(nazev,kontinent,pocetDni));
                System.out.println("---------------------------");
                break;
            case 2:
                System.out.println("---------------------------");
                System.out.println("Realizuj cestu ->");
                z.vyjmiNaRade();
                System.out.println("---------------------------");
                break;
            case 3:
                System.out.println("---------------------------");
                System.out.println("Zobraz misto na rade ->");
                z.nakoukniNaDalsi();
                System.out.println("---------------------------");
                break;
            case 4:
                System.out.println("---------------------------");
                System.out.println("Vypis polozky seznamu ->");
                z.vypisSeznam();
                System.out.println("---------------------------");
                break;
            case 5:
                System.out.println("---------------------------");
                System.out.println("Spocti prumernou delku cesty ->");
                System.out.println("Prumerna delka pobytu je "+z.proumernaDelkaPobytu()+" dni");
                System.out.println("---------------------------");
                break;
            case 6:
                System.out.println("---------------------------");
                System.out.println("Uloz cesty do souboru ->");
                try{
                    try(Writer w = Files.newBufferedWriter(soubor)){
                        for (int i = z.getTop(); i >= 0; i--) {
                            w.write(z.getZasobnikMist()[i].outputDoSouboru());
                            w.write("\n");
                        }
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("---------------------------");
                break;
            case 7:
                System.out.println("---------------------------");
                System.out.println("Konec programu");
                run = false;
                System.out.println("---------------------------");
                break;
        }
    }
}
