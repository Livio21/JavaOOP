package org.example;

public abstract class Transport {
    private String perdorimi;
    private String marka;
    private String ngjyra;
    private String model;

    public Transport(String ngjyra, String marka, String model, String perdorimi){
        this.ngjyra = ngjyra;
        this.marka = marka;
        this.model = model;
        this.perdorimi = perdorimi;
    }

    public String getPerdorimi() {
        return perdorimi;
    }

    public void setPerdorimi(String perdorimi) {
        this.perdorimi = perdorimi;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getNgjyra() {
        return ngjyra;
    }

    public void setNgjyra(String ngjyra) {
        this.ngjyra = ngjyra;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public abstract void boria();
}
