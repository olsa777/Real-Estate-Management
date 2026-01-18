public class Property {
    private int id;
    private String address;
    private double price;
    private int typeId;
    private int cityId;
    private int ownerId;

    public Property(int id, String address, double price, int typeId, int cityId, int ownerId) {
        this.id = id;
        this.address = address;
        this.price = price;
        this.typeId = typeId;
        this.cityId = cityId;
        this.ownerId = ownerId;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public String getAddress() { return address; }
    public double getPrice() { return price; }
    public int getTypeId() { return typeId; }
    public int getCityId() { return cityId; }
    public int getOwnerId() { return ownerId; }
    public void setId(int id) { this.id = id; }
    public void setAddress(String address) { this.address = address; }
    public void setPrice(double price) { this.price = price; }
    public void setTypeId(int typeId) { this.typeId = typeId; }
    public void setCityId(int cityId) { this.cityId = cityId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }

    @Override
    public String toString() {
        return "Property [id=" + id + ", address=" + address + ", price=" + price +
                ", typeId=" + typeId + ", cityId=" + cityId + ", ownerId=" + ownerId + "]";
    }
}
