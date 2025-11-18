//medicine class to create data types for the node class of the linked list
//so each node can hold different types of d

public class Medicine {
    private int id;
    private String name;
    private String manufacturer;
    private double price;
    private int quantity;

    // Constructor
    public Medicine(int id, String name, String manufacturer, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.manufacturer = manufacturer;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Manufacturer: " + manufacturer +
                ", Price: $" + price + ", Quantity: " + quantity;
    }
}