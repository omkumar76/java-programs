public class Bill {

    Customer customer;
    Cart cart;

    double subtotal;
    double discount;
    double total;

    // Constructor
    public Bill(Customer customer, Cart cart) {

        this.customer = customer;
        this.cart = cart;

        subtotal = cart.calculateTotal();

        Discount d = new Discount();

        discount = d.calculateDiscount(
            subtotal, customer.category
        );

        total = subtotal - discount;
    }

    // Display final bill
    public void displayBill() {

        System.out.println("\n================================");
        System.out.println("          RETAIL STORE");
        System.out.println("================================");

        System.out.println("Customer ID: " + customer.customerId);
        System.out.println("Customer Name: " + customer.name);
        System.out.println("Category: " + customer.category);

        cart.displayCart();

        System.out.println("================================");
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + total);
        System.out.println("================================");
    }
}