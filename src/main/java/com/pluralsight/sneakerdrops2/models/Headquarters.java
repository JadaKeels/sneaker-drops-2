package com.pluralsight.sneakerdrops2.models;

public class Headquarters {

    // Fields
    private int headquartersId;
    private String city;
    private String state;
    private String country;

    // Default Constructor
    public Headquarters() {
    }

    // Parameterized Constructor
    public Headquarters(int headquartersId, String city,
                        String state, String country) {
        this.headquartersId = headquartersId;
        this.city = city;
        this.state = state;
        this.country = country;
    }

    // Getters and Setters

    public int getHeadquartersId() {
        return headquartersId;
    }

    public void setHeadquartersId(int headquartersId) {
        this.headquartersId = headquartersId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // toString Method
    @Override
    public String toString() {
        return "Headquarters{" +
                "headquartersId=" + headquartersId +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}