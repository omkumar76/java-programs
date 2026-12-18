import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class BillDAO {

    public boolean saveBill(Bill bill, Payment payment) {

        if (!"Success".equals(payment.status) || bill.cart.count == 0) {
            System.out.println("Invalid Checkout!");
            return false;
        }

        String billSQL = "INSERT INTO bills "
                + "(customer_id, subtotal, discount, total, payment_type, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String itemSQL = "INSERT INTO bill_items "
                + "(bill_id, product_id, quantity, price) "
                + "VALUES (?, ?, ?, ?)";

        String stockSQL = "UPDATE products "
                + "SET stock = stock - ? "
                + "WHERE product_id = ? AND stock >= ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                int billId;

                // 1. Save bill
                try (PreparedStatement ps = con.prepareStatement(
                        billSQL, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, bill.customer.customerId);
                    ps.setDouble(2, bill.subtotal);
                    ps.setDouble(3, bill.discount);
                    ps.setDouble(4, bill.total);
                    ps.setString(5, payment.paymentType);
                    ps.setString(6, payment.status);

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new Exception("Bill ID Not Generated!");
                        }

                        billId = rs.getInt(1);
                    }
                }

                for (int i = 0; i < bill.cart.count; i++) {

                    Product p = bill.cart.products[i];
                    int quantity = bill.cart.quantities[i];

                    // 2. Save purchased products
                    try (PreparedStatement ps = con.prepareStatement(itemSQL)) {

                        ps.setInt(1, billId);
                        ps.setInt(2, p.productId);
                        ps.setInt(3, quantity);
                        ps.setDouble(4, p.price);

                        ps.executeUpdate();
                    }

                    // 3. Reduce product stock
                    try (PreparedStatement ps = con.prepareStatement(stockSQL)) {

                        ps.setInt(1, quantity);
                        ps.setInt(2, p.productId);
                        ps.setInt(3, quantity);

                        int rows = ps.executeUpdate();

                        if (rows == 0) {
                            throw new Exception("Insufficient Stock!");
                        }
                    }
                }

                con.commit();

                System.out.println("Bill Saved Successfully!");
                System.out.println("Bill ID: " + billId);
                System.out.println("Stock Updated Successfully!");

                return true;

            } catch (Exception e) {

                con.rollback();

                System.out.println("Checkout Failed!");
                System.out.println(e.getMessage());

                return false;
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
            return false;
        }
    }
    public void displayBills() {

    String sql = "SELECT bills.bill_id, customers.name, "
            + "bills.total, bills.payment_type, bills.status "
            + "FROM bills JOIN customers "
            + "ON bills.customer_id = customers.customer_id "
            + "ORDER BY bills.bill_id";

    try (Connection con = DBConnection.getConnection();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        System.out.println("\n===== BILL HISTORY =====");

        while (rs.next()) {

            System.out.println("Bill ID: " + rs.getInt("bill_id"));

            System.out.println("Customer: " + rs.getString("name"));

            System.out.println("Total Amount: " + rs.getDouble("total"));

            System.out.println("Payment: " + rs.getString("payment_type"));

            System.out.println("Status: " + rs.getString("status"));

            System.out.println("-------------------------");
        }

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }
}
public void searchBill(int id) {

    String sql = "SELECT bills.*, customers.name "
            + "FROM bills JOIN customers "
            + "ON bills.customer_id = customers.customer_id "
            + "WHERE bills.bill_id = ?";

    String itemSQL = "SELECT products.name, "
            + "bill_items.quantity, bill_items.price "
            + "FROM bill_items JOIN products "
            + "ON bill_items.product_id = products.product_id "
            + "WHERE bill_items.bill_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\n===== BILL DETAILS =====");

            System.out.println("Bill ID: " + rs.getInt("bill_id"));
            System.out.println("Customer: " + rs.getString("name"));

            System.out.println("\n===== PURCHASED PRODUCTS =====");

            try (PreparedStatement ps2 = con.prepareStatement(itemSQL)) {

                ps2.setInt(1, id);

                ResultSet items = ps2.executeQuery();

                while (items.next()) {

                    String name = items.getString("name");
                    int quantity = items.getInt("quantity");
                    double price = items.getDouble("price");

                    System.out.println("Product: " + name);
                    System.out.println("Quantity: " + quantity);
                    System.out.println("Price: " + price);
                    System.out.println("Amount: " + (quantity * price));
                    System.out.println("--------------------");
                }
            }

            System.out.println("Subtotal: " + rs.getDouble("subtotal"));
            System.out.println("Discount: " + rs.getDouble("discount"));
            System.out.println("Final Amount: " + rs.getDouble("total"));
            System.out.println("Payment: " + rs.getString("payment_type"));
            System.out.println("Status: " + rs.getString("status"));

        } else {

            System.out.println("Bill Not Found!");
        }

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }
}
}