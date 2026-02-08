package com.example.demo;

public class Agent extends RealEstateAgency {
    private String agentName;

    public Agent(String agentName, String agencyName) {
        super(agencyName);
        this.agentName = agentName;
    }

    // Getter and Setter
    public String getAgentName() { return agentName; }
    public void setAgentName(String agentName) { this.agentName = agentName; }

    public void displayAgentListings() {
        // Using getters here instead of direct field access is a "best practice"
        System.out.println("Agent " + getAgentName() + " (Works for: " + getAgencyName() + ")");
        for (Property p : getListings()) {
            System.out.println(" - " + p.getAddress() + ": $" + p.getPrice());
        }
    }
}