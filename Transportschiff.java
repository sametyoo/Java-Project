public class Transportschiff extends Schiff {
    private int ladeKapazitaet;

    public Transportschiff(String pName, String pHersteller, int pGeschwindigkeit, int pGewicht, int pLadeKapazitaet){
        super(pName, pHersteller, pGeschwindigkeit, pGewicht);
        this.ladeKapazitaet = pLadeKapazitaet;
    }

    public int getLadeKapazitaet(){
        return ladeKapazitaet;
    }

    public String getInfo() {
        return super.getInfo() + "\nLadekapazität: " + getLadeKapazitaet() + " Tonnen";
    }
}
