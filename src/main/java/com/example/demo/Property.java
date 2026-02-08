package com.example.demo;

public class Property {
    private int id;
    private String address;
    private double price;
    // 1. Default constructor (REQUIRED for Spring/JSON mapping)
    public Property() {}
    public Property(String address, double price) {
        this.address = address;
        this.price = price;
    }
    public Property(int id, String address, double price) {
        this.id = id;
        this.address = address;
        this.price = price;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }

    public String getAddress() {
        return address;
    }

    public int getId() { return id; }

    @Override
    public String toString() {
        return "ID: [" + id + "] Address: " + address + " | Price: $" + price;
    }
}