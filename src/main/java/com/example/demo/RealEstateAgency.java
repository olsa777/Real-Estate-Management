package com.example.demo;

import java.util.ArrayList;
import java.util.List;

public class RealEstateAgency {
    protected String agencyName;
    protected List<Property> listings;

    public RealEstateAgency(String agencyName) {
        this.agencyName = agencyName;
        this.listings = new ArrayList<>();
    }

    // Getters
    public String getAgencyName() { return agencyName; }
    public List<Property> getListings() { return listings; }

    // Setters
    public void setAgencyName(String agencyName) { this.agencyName = agencyName; }
    public void setListings(List<Property> listings) { this.listings = listings; }

    public void addProperty(Property p) {
        listings.add(p);
    }
}