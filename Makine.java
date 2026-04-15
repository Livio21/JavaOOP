package org.example;

public class Makine extends Transport implements Shpejtesi{

    private int noSediljet;
    private double kilometrat;


    public Makine(String ngjyra, String marka, String model, int noSediljet, double kilometrat , String perdorimi){
        super(ngjyra,marka,model,perdorimi);
        this.noSediljet = noSediljet;
        this.kilometrat = kilometrat;
    }

    public int getNoSediljet() {
        return noSediljet;
    }

    public void setNoSediljet(int noSediljet) {
        this.noSediljet = noSediljet;
    }

    public double getKilometrat() {
        return kilometrat;
    }

    public void setKilometrat(double kilometrat) {
        this.kilometrat = kilometrat;
    }

    public void printMakine(){
        System.out.println("Ngjyra:");
        System.out.println(super.getNgjyra());
        System.out.println("Kilometrat:");
        System.out.println(this.kilometrat);
    }

    @Override
    public void boria() {
        System.out.println("Beep");
    }

    @Override
    public void ecenMeShpejtesi() {
        System.out.println("100km/h");
    }
}
