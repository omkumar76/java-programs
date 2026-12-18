import java.util.Scanner;

public class BillingMenu {

    public void showMenu(Scanner sc) {

        ProductDAO productDAO = new ProductDAO();
        CustomerDAO customerDAO = new CustomerDAO();

        Cart cart = new Cart();

        System.out.print("Enter Customer ID: ");
        int customerId = InputHelper.readInt(sc);

        Customer customer = customerDAO.searchCustomer(customerId);

        if (customer == null) {
            System.out.println("Customer Not Found!");
            return;
        }

        System.out.println("Welcome " + customer.name);
        System.out.println("Category: " + customer.category);

        int choice;

        do {

            System.out.println("\n===== BILLING MENU =====");
            System.out.println("1. Display Available Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Display Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = InputHelper.readInt(sc);

            switch (choice) {

                case 1:

                    productDAO.displayProducts();
                    break;

                case 2:

                    System.out.print("Enter Product ID: ");
                    int id = InputHelper.readInt(sc);

                    Product p = productDAO.searchProduct(id);

                    if (p != null) {

                        System.out.print("Enter Quantity: ");
                        int quantity = InputHelper.readInt(sc);

                        cart.addToCart(p, quantity);

                    } else {
                        System.out.println("Product Not Found!");
                    }

                    break;

                case 3:

                    cart.displayCart();
                    break;

                case 4:

                    if (cart.count == 0) {
                        System.out.println("Cart is Empty!");
                        break;
                    }

                    Bill bill = new Bill(customer, cart);

                    bill.displayBill();

                    Payment payment = new Payment();

                    if (payment.makePayment(bill.total, sc)) {

                        BillDAO dao = new BillDAO();

                        if (dao.saveBill(bill, payment)) {

                            System.out.println("Checkout Completed!");
                            return;

                        } else {
                            System.out.println("Checkout Failed!");
                        }

                    } else {
                        System.out.println("Payment Failed!");
                    }

                    break;

                case 5:

                    System.out.println("Returning to Main Menu...");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }
}