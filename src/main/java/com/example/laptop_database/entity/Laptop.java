package com.example.laptop_database.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "laptop")
public class Laptop {

    private Laptop(){}

    public Laptop(String brand, String model, int ram, int storage) {
        this.brand = brand;
        this.model = model;
        this.ram = ram;
        this.storage = storage;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "macId")
    private int mac_address;

    private String brand;

    private String model;

    @Column(name = "ram_Size")
    private int ram;

    private int storage;

    public int getMac_address() {
        return mac_address;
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

    public int getStorage() {
        return storage;
    }

    public void setStorage(int storage) {
        this.storage = storage;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    @Override
    public String toString() {
        return "laptop{" +
                "mac_address=" + mac_address +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", ram=" + ram +
                ", storage=" + storage +
                '}';
    }
}
