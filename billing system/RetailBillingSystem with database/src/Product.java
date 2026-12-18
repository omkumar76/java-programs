public class Product {

    int productId;
    String name;
    double price;
    int stock;

    // Constructor
    public Product(int productId, String name,
                   double price, int stock) {

        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Display product details
    public void displayProduct() {

        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Stock: " + stock);
    }
}