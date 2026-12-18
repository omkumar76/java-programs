public class Customer {

    int customerId;
    String name;
    String category;

    // Constructor
    public Customer(int customerId, String name, String category) {

        this.customerId = customerId;
        this.name = name;
        this.category = category;
    }

    // Display customer details
    public void displayCustomer() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
    }
}