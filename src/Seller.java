public class Seller extends Person {
    public Seller(int id, String name, String phone, String email) {
        super(id, name, phone, email);
    }

    @Override
    public String getRoleDescription() {
        return "Seller: " + name;
    }

    @Override
    public String toString() {
        return "Seller [id=" + id + ", name=" + name + ", phone=" + phone + ", email=" + email + "]";
    }
}
