public class Cart {

    Product[] products = new Product[20];
    int[] quantities = new int[20];

    int count = 0;

    // Add product to cart
    public void addToCart(Product p, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid Quantity!");
            return;
        }

        if (quantity > p.stock) {
            System.out.println("Insufficient Stock!");
            return;
        }

        // Check if product already exists in cart
        for (int i = 0; i < count; i++) {

            if (products[i].productId == p.productId) {

                if (quantities[i] + quantity > p.stock) {
                    System.out.println("Insufficient Stock!");
                    return;
                }

                quantities[i] += quantity;

                System.out.println("Cart Updated Successfully!");
                return;
            }
        }

        if (count == products.length) {
            System.out.println("Cart is Full!");
            return;
        }

        products[count] = p;
        quantities[count] = quantity;

        count++;

        System.out.println("Product Added to Cart!");
    }

    // Display cart
    public void displayCart() {

        System.out.println("\n===== SHOPPING CART =====");

        for (int i = 0; i < count; i++) {

            System.out.println("Product: " + products[i].name);
            System.out.println("Price: " + products[i].price);
            System.out.println("Quantity: " + quantities[i]);

            double amount = products[i].price * quantities[i];

            System.out.println("Amount: " + amount);
            System.out.println("----------------");
        }

        System.out.println("Subtotal: " + calculateTotal());
    }

    // Calculate total amount
    public double calculateTotal() {

        double total = 0;

        for (int i = 0; i < count; i++) {

            total += products[i].price * quantities[i];
        }

        return total;
    }
}