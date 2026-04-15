package org.example;

public class Person implements Shpejtesi{

    private long id;
    private String emri;
    private String mbiemri;
    private String birthdate;

    public Person(long id, String emri, String mbiemri, String birthdate) {
        this.id = id;
        this.emri = emri;
        this.mbiemri = mbiemri;
        this.birthdate = birthdate;
    }

    public long getId() {
        return id;
    }

    public String getEmri() {
        return emri;
    }

    public String getMbiemri() {
        return mbiemri;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setEmri(String emri) {
        this.emri = emri;
    }

    public void setMbiemri(String mbiemri) {
        this.mbiemri = mbiemri;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    @Override
    public void ecenMeShpejtesi() {
        System.out.println("Ecen me 15km/h.");
    }
}
