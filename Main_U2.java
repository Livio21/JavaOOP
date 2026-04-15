package org.example;


public class Main {

    public static void main(String[] args) {

       Building ndertes = new Building(1234,"Ndertes","Tirane");
       Residential pallat = new Residential(12345,"Residence","Durres",20);
       Commercial zyra = new Commercial(123,"Komercial","Fier",15);

       ndertes.printAddress();
       pallat.printAddress();
       zyra.printAddress();

       //Variable eshte private dhe nuk ka metode getter per te marr vleren, nuk funksionon
       System.out.println(zyra.officeNr);

    }

}