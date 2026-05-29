import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    private final List<Product> products = new ArrayList<>();


    public void addProduct(Product product) {

        if (product != null) {

            products.add(product);
        }
    }


    public List<Product> getProducts() {

        List<Product> copiedList = new ArrayList<>(products);

        return copiedList;
    }


    public double getTotalValue() {

        double total = 0;

        for (Product p : products) {

            double value = p.getPrice() * p.getQuantity();

            total += value;
        }

        return total;
    }
}