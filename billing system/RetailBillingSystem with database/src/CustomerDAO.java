import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CustomerDAO {

    // READ Operation
    public void displayCustomers() {

        String sql = "SELECT * FROM customers";

        try (
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                Customer c = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("category")
                );

                c.displayCustomer();
                System.out.println("----------------");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // INSERT Operation
    public void addCustomer(Customer c) {
        if (c.customerId <= 0 || c.name.trim().isEmpty()) {

    System.out.println("Invalid Customer Details!");
    return;
}

if (!c.category.equalsIgnoreCase("Premium")
        && !c.category.equalsIgnoreCase("Regular")) {

    System.out.println("Invalid Customer Category!");
    return;
}
        String sql = "INSERT INTO customers VALUES (?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, c.customerId);
            ps.setString(2, c.name);
            ps.setString(3, c.category);

            ps.executeUpdate();

            System.out.println("Customer Added Successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void updateCustomer(int id, String name, String category) {
        if (id <= 0 || name.trim().isEmpty()) {

    System.out.println("Invalid Customer Details!");
    return;
}

if (!category.equalsIgnoreCase("Premium")
        && !category.equalsIgnoreCase("Regular")) {

    System.out.println("Invalid Customer Category!");
    return;
}
    String sql = "UPDATE customers SET name = ?, category = ? WHERE customer_id = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setString(1, name);
        ps.setString(2, category);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Customer Updated Successfully!");
        } else {
            System.out.println("Customer Not Found!");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
public void deleteCustomer(int id) {

    String sql = "DELETE FROM customers WHERE customer_id = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Customer Deleted Successfully!");
        } else {
            System.out.println("Customer Not Found!");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
public Customer searchCustomer(int id) {

    String sql = "SELECT * FROM customers WHERE customer_id = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            Customer c = new Customer(
                rs.getInt("customer_id"),
                rs.getString("name"),
                rs.getString("category")
            );

            return c;
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }

    return null;
}

    

}