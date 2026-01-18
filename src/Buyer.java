public class Buyer extends Person {
    private double budget;
    private int cityId; // предпочитаемый город

    public Buyer(int id, String name, String phone, String email, double budget, int cityId) {
        super(id, name, phone, email);
        this.budget = budget;
        this.cityId = cityId;
    }

    public double getBudget() { return budget; }
    public int getCityId() { return cityId; }

    @Override
    public String getRoleDescription() {
        return "Buyer: " + name + ", Budget: " + budget + ", City ID: " + cityId;
    }

    @Override
    public String toString() {
        return "Buyer [id=" + id + ", name=" + name + ", phone=" + phone +
                ", email=" + email + ", budget=" + budget + ", cityId=" + cityId + "]";
    }
}
