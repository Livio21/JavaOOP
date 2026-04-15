package org.example;

public class Building {
    private long id;
    public String tipi;
    public String adresa;


    public Building(long id, String tipi, String adresa) {
        this.id = id;
        this.tipi = tipi;
        this.adresa = adresa;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTipi() {
        return tipi;
    }

    public void setTipi(String tipi) {
        this.tipi = tipi;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public void printAddress(){
        System.out.println("Building address is: " + this.adresa);
    }
}
