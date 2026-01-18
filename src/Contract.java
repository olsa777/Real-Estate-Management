import java.sql.Date;

public class Contract {
    private int id;
    private int agentId;
    private int buyerId;
    private int sellerId;
    private int propertyId;
    private Date contractDate;
    private double price;

    public Contract(int id, int agentId, int buyerId, int sellerId, int propertyId, Date contractDate, double price) {
        this.id = id;
        this.agentId = agentId;
        this.buyerId = buyerId;
        this.sellerId = sellerId;
        this.propertyId = propertyId;
        this.contractDate = contractDate;
        this.price = price;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public int getAgentId() { return agentId; }
    public int getBuyerId() { return buyerId; }
    public int getSellerId() { return sellerId; }
    public int getPropertyId() { return propertyId; }
    public Date getContractDate() { return contractDate; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Contract [id=" + id + ", agentId=" + agentId + ", buyerId=" + buyerId +
                ", sellerId=" + sellerId + ", propertyId=" + propertyId +
                ", contractDate=" + contractDate + ", price=" + price + "]";
    }
}
