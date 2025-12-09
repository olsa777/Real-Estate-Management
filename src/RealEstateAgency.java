public class RealEstateAgency {
    private int  REAID;
    private static int id_gen = 1;
    private String agencyName;
    public Agent agent;

    RealEstateAgency() {
        REAID = id_gen++;
    }

    RealEstateAgency(String agencyName, Agent agent) {
        this();
        this.agencyName = agencyName;
        this.agent = agent;
    }
    public String getagencyname() {
        return agencyName;
    }
    public void setagencyname(String agencyName) {
        this.agencyName = agencyName;
    }
    public Agent getAgent() { return agent; }
    public void setAgent(Agent agent) { this.agent = agent; }

    public String getInfoREA() {
        return REAID + " " + agencyName + " " + agent.introduce();
    }
}
