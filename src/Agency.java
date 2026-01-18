public class Agency {
    private int id;
    private String name;
    private String location;
    private String contactInfo;

    public Agency(int id, String name, String location, String contactInfo) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.contactInfo = contactInfo;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getContactInfo() { return contactInfo; }

    @Override
    public String toString() {
        return "Agency [id=" + id + ", name=" + name + ", location=" + location + "]";
    }
}