public class Product {

    private int id;

    private String name;

    private int quantity;

    private double price;


    public Product(int id, String name, int quantity, double price) {

        this.id = id;

        this.name = name;

        this.quantity = quantity;

        this.price = price;
    }


    public int getId() {

        return this.id;
    }


    public String getName() {

        return name;
    }


    public int getQuantity() {

        int currentQuantity = quantity;

        return currentQuantity;
    }


    public double getPrice() {

        double currentPrice = this.price;

        return currentPrice;
    }
}