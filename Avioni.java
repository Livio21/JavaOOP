package org.example;

public class Avioni extends Transport implements Shpejtesi{

    public Avioni(String ngjyra,String marka, String model, String perdorimi){
        super(ngjyra,marka,model,perdorimi);
    }

    @Override
    public void ecenMeShpejtesi() {
        System.out.println("500km/h");
    }

    @Override
    public void boria() {
        System.out.println("S'ka bori.");

    }
}
