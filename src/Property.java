import java.util.Objects;

public class Property {
    private int Property_id;
    private static int id_gen = 1;
    private String address;
    private double area;
    private String city;
    private double price;

    // Constructor
    Property() {
        Property_id = id_gen++; // ID generator
    }

    // Constructor with parameters
    Property(String city, String address, double price, double area) {
        this();
        setAddress(address);
        setArea(area);
        setCity(city);
        setPrice(price);
    }

    // Getters and Setters
    public int getId() { return Property_id; }
    public void setId(int Property_id) { this.Property_id = Property_id; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public double getArea() { return area; }
    public void setArea(double area) { this.area = area; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // Method to get property information
    public String getInfo() {
        return Property_id + " " + address + " " + area + " sqm " + city + " " + price;
    }

    // Method to compare two properties by price
    public boolean compare(Property other) {
        return this.price > other.price;
    }

    // Override toString() for meaningful output
    @Override
    public String toString() {
        return "Property ID: " + Property_id + ", Address: " + address + ", Area: " + area + " sqm, City: " + city + ", Price: " + price;
    }

    // Override equals() to compare properties based on ID, address, city, and price
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Property property = (Property) obj;
        return Property_id == property.Property_id && Double.compare(property.price, price) == 0 &&
                address.equals(property.address) && city.equals(property.city);
    }

    // Override hashCode() based on the fields
    @Override
    public int hashCode() {
        return Objects.hash(Property_id, address, city, price);
    }
}
