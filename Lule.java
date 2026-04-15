package org.example;

public class Lule {
    private String ngjyra;
    private int nPetalet;

    public Lule(String ngjyra,int nPetalet){
        this.ngjyra = ngjyra;
        this.nPetalet = nPetalet;
    }

    public String getNgjyra() {
        return ngjyra;
    }

    public int getnPetalet() {
        return nPetalet;
    }

    public void setNgjyra(String ngjyra) {
        this.ngjyra = ngjyra;
    }

    public void setnPetalet(int nPetalet) {
        this.nPetalet = nPetalet;
    }


    public void printLule(){
        System.out.println("Ngjyra: "+this.ngjyra);
        System.out.println("Petalet:"+this.nPetalet);
    }
}
