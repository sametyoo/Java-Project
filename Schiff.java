

class Schiff{
    private String name;
    private String hersteller;
    private int geschwindigkeit;
    private int gewicht;

    public Schiff(String pName, String pHersteller, int pGeschwindigkeit, int pGewicht){
        this.name = pName;
        this.hersteller = pHersteller;
        this.geschwindigkeit = pGeschwindigkeit;
        this.gewicht = pGewicht;
    }

    public String getName(){
        return this.name;
    }

    public String getHersteller(){
        return this.hersteller;
    }

    public int getGeschwindigkeit(){
        return this.geschwindigkeit;
    }

    public int getGewicht(){
        return this.gewicht;
    }

    public String getInfo() {
        return "Name: " + getName() + "\n"
                + "Hersteller: " + getHersteller() + "\n"
                + "Geschwindigkeit: " + getGeschwindigkeit() + " Knoten\n"
                + "Gewicht: " + getGewicht() + " Tonnen";
    }
}