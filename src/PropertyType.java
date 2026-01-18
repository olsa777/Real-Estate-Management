public class PropertyType {
    private int id;
    private String typeName;

    public PropertyType(int id, String typeName) {
        this.id = id;
        this.typeName = typeName;
    }

    public int getId() { return id; }
    public String getTypeName() { return typeName; }

    @Override
    public String toString() {
        return "PropertyType [id=" + id + ", typeName=" + typeName + "]";
    }
}