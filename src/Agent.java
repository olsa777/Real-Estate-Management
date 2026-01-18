public class Agent extends Person {
    private int agencyId;

    public Agent(int id, String name, String phone, String email, int agencyId) {
        super(id, name, phone, email);
        this.agencyId = agencyId;
    }

    public int getAgencyId() { return agencyId; }

    // Переопределяем метод для агента
    @Override
    public String getRoleDescription() {
        return "Agent: " + name + ", Agency ID: " + agencyId;
    }

    @Override
    public String toString() {
        return "Agent [id=" + id + ", name=" + name + ", phone=" + phone +
                ", email=" + email + ", agencyId=" + agencyId + "]";
    }
}
