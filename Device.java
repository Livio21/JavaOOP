package org.example;

public class Device {
     private String brand = "Generic";
     private String model = "No-model";

    public Device(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void startDevice(){
        System.out.println("Device started");
    }

    public void stopDevice(){
        System.out.println("Device stopped");
    }

}
