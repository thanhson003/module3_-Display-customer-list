package com.example.demo.model;

public class Customer {
    private String name;
    private String dob;
    private String address;
    private String imagePath;

    public Customer() {}

    public Customer(String name, String dob, String address, String imagePath) {
        this.name = name;
        this.dob = dob;
        this.address = address;
        this.imagePath = imagePath;
    }

    // Getters và Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}
