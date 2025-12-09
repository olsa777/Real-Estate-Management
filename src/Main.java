import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Property p1 = new Property("Almaty", "Abay15", 250000, 120);
        Property p2 = new Property("Astana", "Turan10", 310000, 150);

        Agent agent = new Agent("Olzhas", "Akhonov");

        // Create Agency
        RealEstateAgency agency = new RealEstateAgency("Dom byta", agent);

        // Output information
        System.out.println(p1.getInfo());
        System.out.println(p2.getInfo());
        System.out.println("-----------------------");
        System.out.println(agent.introduce());
        System.out.println(agency.getInfoREA());

        System.out.println("-----------------------");
        if (p1.compare(p2)) {
            System.out.println("Property 1 is more exgghpensive.");
        } else {
            System.out.println("Property 2 is m;ore expensive.");
        }
    }
}
