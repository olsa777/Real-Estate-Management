import java.util.Objects;

public class RealEstateAgency {
    private int REAID;
    private static int id_gen = 1;
    private String agencyName;
    private Agent agent;

    // Constructor
    RealEstateAgency() {
        REAID = id_gen++;
    }

    // Constructor with agency name and agent
    RealEstateAgency(String agencyName, Agent agent) {
        this();
        this.agencyName = agencyName;
        this.agent = agent;
    }

    // Getters and Setters
    public String getAgencyName() { return agencyName; }
    public void setAgencyName(String agencyName) { this.agencyName = agencyName; }
    public Agent getAgent() { return agent; }
    public void setAgent(Agent agent) { this.agent = agent; }

    // Method to get agency information
    public String getInfoREA() {
        return REAID + " " + agencyName + " " + agent.introduce();
    }

    // Override toString() for meaningful output
    @Override
    public String toString() {
        return "Agency ID: " + REAID + ", Agency Name: " + agencyName + ", Agent: " + agent;
    }

    // Override equals() to compare agencies based on ID, name, and agent
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RealEstateAgency agency = (RealEstateAgency) obj;
        return REAID == agency.REAID && agencyName.equals(agency.agencyName) && this.agent.equals(agency.agent);
    }

    // Override hashCode() based on the fields
    @Override
    public int hashCode() {
        return Objects.hash(REAID, agencyName, agent);
    }
}
