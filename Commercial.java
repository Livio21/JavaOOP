package org.example;

public class Commercial extends Building{
    private int officeNr;

    public Commercial(long id, String tipi, String adresa, int officeNr) {
        super(id, tipi, adresa);
        this.officeNr = officeNr;
    }

    public void setOfficeNr(int officeNr) {
        this.officeNr = officeNr;
    }

    @Override
    public void printAddress(){
        System.out.println("Commercial Building address is:"+ super.getAdresa() +" and it has "+this.officeNr+" offices");
    }

}
