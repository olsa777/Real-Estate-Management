package com.example.demo;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RealEstateAgencyDAO agencyDAO = new RealEstateAgencyDAO();
        AgentDAO agentDAO = new AgentDAO();
        PropertyDAO propertyDAO = new PropertyDAO();

        while (true) {
            System.out.println("\n=== REAL ESTATE SYSTEM ===");
            System.out.println("1. Add Agency, Agent, & Property");
            System.out.println("2. View All Properties");
            System.out.println("3. Delete a Property");
            System.out.println("4. Update Property");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 0) break;

            switch (choice) {
                case 1:
                    System.out.print("Agency Name: ");
                    String agencyName = sc.nextLine();
                    RealEstateAgency agency = new RealEstateAgency(agencyName);
                    int agencyId = agencyDAO.saveAgency(agency);

                    System.out.print("Agent Name: ");
                    String agentName = sc.nextLine();
                    Agent agent = new Agent(agentName, agencyName);
                    agentDAO.saveAgent(agent, agencyId);

                    boolean adding = true;
                    while (adding) {
                        System.out.print("Property Address: ");
                        String addr = sc.nextLine();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();

                        // 1. Создаем объект (по умолчанию id будет 0)
                        Property p = new Property(addr, price);

                        // 2. DAO сохраняет его в БД и записывает в объект настоящий ID
                        int newId = propertyDAO.saveProperty(p, agencyId);

                        // 3. Теперь объект p.getId() вернет не 0, а реальный номер
                        System.out.println("Saved successfully with ID: " + p.getId());

                        System.out.print("Add another property to this agency? (y/n): ");
                        if (!sc.nextLine().equalsIgnoreCase("y")) adding = false;
                    }
                    break;
                case 2:
                    // --- SELECT LOGIC ---
                    System.out.println("\n--- Current Listings ---");
                    List<Property> allProps = propertyDAO.getAllProperties();
                    for (Property prop : allProps) {
                        // Assuming you added an 'id' field to your Property class
                        System.out.println(prop.toString());
                    }
                    break;

                case 3:
                    System.out.print("Enter the ID of the property you want to delete: ");
                    while (!sc.hasNextInt()) { // Validation to ensure they enter a number
                        System.out.println("Please enter a valid numeric ID.");
                        sc.next();
                    }
                    int idToDelete = sc.nextInt();
                    sc.nextLine(); // Clear the buffer

                    propertyDAO.deletePropertyById(idToDelete);
                    break;

                // Inside the switch(choice) block in Main.java
                case 4:
                    System.out.println("\n--- Update Property ---");
                    System.out.print("Enter the ID of the property to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine(); // Clear buffer

                    System.out.print("Enter new Address: ");
                    String newAddr = sc.nextLine();

                    System.out.print("Enter new Price: ");
                    double newPrice = sc.nextDouble();
                    sc.nextLine(); // Clear buffer

                    propertyDAO.updateProperty(updateId, newAddr, newPrice);
                    break;
            }
        }
        System.out.println("Exiting system...");
        sc.close();
    }
}