package org.example;

public class Residential extends Building{
    int apartmentsNr;


    public Residential(long id, String tipi, String adresa, int apartmentsNr) {
        super(id, tipi, adresa);
        this.apartmentsNr = apartmentsNr;
    }

    public int getApartmentsNr() {
        return apartmentsNr;
    }

    public void setApartmentsNr(int apartmentsNr) {
        this.apartmentsNr = apartmentsNr;
    }

    @Override
    public void printAddress(){
        System.out.println("Residential Building address is: " + super.getAdresa());
    }
}

