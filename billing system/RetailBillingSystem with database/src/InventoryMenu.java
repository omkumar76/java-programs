import java.util.Scanner;

public class InventoryMenu {

    public void showMenu(Scanner sc) {

        ProductDAO dao = new ProductDAO();

        int choice;

        do {

            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = InputHelper.readInt(sc);

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = InputHelper.readInt(sc);
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = InputHelper.readDouble(sc);

                    System.out.print("Enter Stock: ");
                    int stock = InputHelper.readInt(sc);

                    Product p = new Product(id, name, price, stock);
                    dao.addProduct(p);
                    break;

                case 2:
                    dao.displayProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int updateId = InputHelper.readInt(sc);

                    System.out.print("Enter New Price: ");
                    double newPrice = InputHelper.readDouble(sc);

                    System.out.print("Enter New Stock: ");
                    int newStock = InputHelper.readInt(sc);

                    dao.updateProduct(updateId, newPrice, newStock);
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int deleteId = InputHelper.readInt(sc);

                    dao.deleteProduct(deleteId);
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