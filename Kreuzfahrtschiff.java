public class Kreuzfahrtschiff extends Schiff {
    private int passagierKapazitaet;
    private boolean hochseetauglich;

    public Kreuzfahrtschiff(String pName, String pHersteller, int pGeschwindigkeit, int pGewicht, int pPassagierKapazitaet, boolean pHochseetauglich) {
        super(pName, pHersteller, pGeschwindigkeit, pGewicht);
        this.passagierKapazitaet = pPassagierKapazitaet;
        this.hochseetauglich = pHochseetauglich;
    }

    public int getPassagierKapazitaet(){
        return passagierKapazitaet;
    }

    public boolean isHochseetauglich() {
        return hochseetauglich;
    }

    public String getInfo() {
        return super.getInfo() + "\nPassagierkapazität: " + getPassagierKapazitaet() + " Passagiere\nHochseetauglich: " + isHochseetauglich();
    }
}
