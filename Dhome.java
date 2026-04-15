package org.example;

public class Dhome {
    private double siperfaqe;
    private int kati;
    private String lloji;


    public Dhome(double siperfaqe, int kati, String lloji) {
        this.siperfaqe = siperfaqe;
        this.kati = kati;
        this.lloji = lloji;
    }

    public double getSiperfaqe() {
        return siperfaqe;
    }

    public void setSiperfaqe(double siperfaqe) {
        this.siperfaqe = siperfaqe;
    }

    public int getKati() {
        return kati;
    }

    public void setKati(int kati) {
        this.kati = kati;
    }

    public String getLloji() {
        return lloji;
    }

    public void setLloji(String lloji) {
        this.lloji = lloji;
    }
}
