import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryMenu inventory = new InventoryMenu();
        CustomerMenu customer = new CustomerMenu();
        BillingMenu billing = new BillingMenu();
        BillDAO billDAO = new BillDAO();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     RETAIL BILLING SYSTEM");
            System.out.println("================================");

            System.out.println("1. Inventory Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Billing System");
            System.out.println("4. Bill History");
            System.out.println("5. Search Bill by ID");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = InputHelper.readInt(sc);

            switch (choice) {

                case 1:
                    inventory.showMenu(sc);
                    break;

                case 2:
                    customer.showMenu(sc);
                    break;

                case 3:
                    billing.showMenu(sc);
                    break;

                case 4:
                    billDAO.displayBills();
                    break;

                case 5:
                    System.out.print("Enter Bill ID: ");
                    int id = InputHelper.readInt(sc);
                    billDAO.searchBill(id);
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}