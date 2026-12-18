import java.util.Scanner;

public class CustomerMenu {

    public void showMenu(Scanner sc) {

        CustomerDAO dao = new CustomerDAO();

        int choice;

        do {

            System.out.println("\n===== CUSTOMER MANAGEMENT =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Display Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Search Customer");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = InputHelper.readInt(sc);

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer ID: ");
                    int id = InputHelper.readInt(sc);
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    Customer c = new Customer(id, name, category);
                    dao.addCustomer(c);
                    break;

                case 2:
                    dao.displayCustomers();
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    int updateId = InputHelper.readInt(sc);
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Category: ");
                    String newCategory = sc.nextLine();

                    dao.updateCustomer(updateId, newName, newCategory);
                    break;

                case 4:
                    System.out.print("Enter Customer ID: ");
                    int deleteId = InputHelper.readInt(sc);

                    dao.deleteCustomer(deleteId);
                    break;

                case 5:
                    System.out.print("Enter Customer ID: ");
                    int searchId = InputHelper.readInt(sc);

                    Customer customer = dao.searchCustomer(searchId);

                    if (customer != null) {
                        customer.displayCustomer();
                    } else {
                        System.out.println("Customer Not Found!");
                    }
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }
}