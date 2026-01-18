public class Main {
    public static void main(String[] args) {
        Person agent = new Agent(1, "Алия", "+77001234567", "aliya@mail.com", 101);
        Person buyer = new Buyer(2, "Жансая", "+77009876543", "zhansaya@mail.com", 10000000, 5);
        Person seller = new Seller(3, "Марат", "+77007654321", "marat@mail.com");

        // Полиморфизм — вызов одного метода для всех
        System.out.println(agent.getRoleDescription());
        System.out.println(buyer.getRoleDescription());
        System.out.println(seller.getRoleDescription());
    }
}
