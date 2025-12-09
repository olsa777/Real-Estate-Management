public class Property {
    private int Property_id;
    private static int id_gen = 1;
    private String adress;
    private double area;
    private String city;
    private double price;
    Property(){
        Property_id = id_gen++;//id generator
    }
    Property(String city, String adress, double price, double area){
        this();
        setAdress(adress);
        setArea(area);
        setCity(city);
        setPrice(price);}
    public int getId() {return Property_id;}
    public void setId(int Property_id) {this.Property_id = Property_id;}
    public String getAdress() {return adress;}
    public void setAdress(String adress) {this.adress = adress;}
    public double getArea() {return area;}
    public void setArea(double area) {this.area = area;}
    public String getCity() {return city;}
    public void setCity(String city) {this.city = city;}
    public double getPrice() {return price;}
    public void setPrice(double price) {this.price = price;}
    public String getInfo(){
        return Property_id + " " + adress + "sqm " + area + " " + city + " " + price;
    }
    public boolean compare(Property other){
        return this.price > other.price;
    }
}



