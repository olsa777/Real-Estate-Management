import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input for Property 1
        System.out.print("Enter the city for Property 1: ");
        String city1 = scanner.nextLine();
        System.out.print("Enter the address for Property 1: ");
        String address1 = scanner.nextLine();
        System.out.print("Enter the price for Property 1: ");
        double price1 = scanner.nextDouble();
        System.out.print("Enter the area for Property 1: ");
        double area1 = scanner.nextDouble();
        scanner.nextLine();  // to clear the buffer

        // Input for Property 2
        System.out.print("Enter the city for Property 2: ");
        String city2 = scanner.nextLine();
        System.out.print("Enter the address for Property 2: ");
        String address2 = scanner.nextLine();
        System.out.print("Enter the price for Property 2: ");
        double price2 = scanner.nextDouble();
        System.out.print("Enter the area for Property 2: ");
        double area2 = scanner.nextDouble();
        scanner.nextLine();  // to clear the buffer

        // Input for Agent
        System.out.print("Enter the first name of the agent: ");
        String agentFirstName = scanner.nextLine();
        System.out.print("Enter the last name of the agent: ");
        String agentLastName = scanner.nextLine();

        // Create Property and Agent objects
        Property p1 = new Property(city1, address1, price1, area1);
        Property p2 = new Property(city2, address2, price2, area2);
        Agent agent = new Agent(agentFirstName, agentLastName);

        // Create RealEstateAgency
        RealEstateAgency agency = new RealEstateAgency("Dom byta", agent);

        // Output Property information
        System.out.println("\n--- Property Information ---");
        System.out.println(p1.getInfo());
        System.out.println(p2.getInfo());
        System.out.println("-----------------------");

        // Output Agent and Agency info
        System.out.println(agent.introduce());
        System.out.println(agency.getInfoREA());

        System.out.println("-----------------------");

        // Compare prices
        if (p1.compare(p2)) {
            System.out.println("Property 1 is more expensive.");
        } else {
            System.out.println("Property 2 is more expensive.");
        }

        scanner.close();
    }
}
