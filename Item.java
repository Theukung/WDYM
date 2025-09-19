public class Item {
    // Private instance variables
    private String name;
    private float price;
    private int quantity;
    
    // Default constructor
    public Item() {
        this.name = "";
        this.price = 0.0f;
        this.quantity = 0;
    }
    
    // Parameterized constructor
    public Item(String name, float price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    // Getter methods
    public String getName() {
        return name;
    }
    
    public float getPrice() {
        return price;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    // Setter methods
    public void setName(String name) {
        this.name = name;
    }
    
    public void setPrice(float price) {
        this.price = price;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    // Method to calculate total value
    public float getTotalValue() {
        return price * quantity;
    }
    
    // toString method for string representation
    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", totalValue=" + getTotalValue() +
                '}';
    }
}
