public class Parkoviste {
    private int pocetMist = 30;


    protected synchronized void vjezd(int pocet){
        if  (pocet < pocetMist){
            pocetMist = pocetMist - pocet;
            System.out.println("Vjelo " + pocet + " aut, volných míst zbývá " + pocetMist);
        }
        else{
            System.out.println("Není dostatek volných míst na parkovišti.");
        }
    }

    protected synchronized void vyjezd(int pocet) throws IllegalArgumentException{
        if (pocet > 30 || pocet < 0 || (pocetMist + pocet) > 30){
            throw new IllegalArgumentException();
        }
        else{
            pocetMist = pocetMist + pocet;
            System.out.println("Vyjelo " + pocet + " aut, volných míst zbývá " + pocetMist);
        }
    }

    public synchronized int getPocetMist() {
        return pocetMist;
    }
}
