public class Agent {
    private int Agent_id;
    private static int id_gen = 1;
    private String name;
    private String surname;

    // Constructor
    Agent() {
        Agent_id = id_gen++;
    }

    // Constructor with name and surname
    Agent(String name, String surname) {
        this();
        setName(name);
        setSurname(surname);
    }

    // Getter and Setter for name
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Getter and Setter for surname
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    // Method to introduce the agent
    public String introduce() {
        return Agent_id + " " + name + " " + surname;
    }

    // Override toString() to provide meaningful output
    @Override
    public String toString() {
        return "Agent ID: " + Agent_id + ", Name: " + name + " " + surname;
    }

    // Override equals() to compare agents based on ID, name, and surname
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Agent agent = (Agent) obj;
        return Agent_id == agent.Agent_id && name.equals(agent.name) && surname.equals(agent.surname);
    }

    // Override hashCode() to generate hash based on the agent's ID, name, and surname
    @Override
    public int hashCode() {
        return Objects.hash(Agent_id, name, surname);
    }
}
