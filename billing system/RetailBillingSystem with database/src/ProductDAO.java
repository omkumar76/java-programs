import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ProductDAO {

    // READ Operation
    public void displayProducts() {

        String sql = "SELECT * FROM products";

        try (
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                Product p = new Product(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("stock")
                );

                p.displayProduct();
                System.out.println("----------------");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // INSERT Operation
    public void addProduct(Product p) {
        if (p.productId <= 0 || p.price <= 0 || p.stock < 0
        || p.name.trim().isEmpty()) {

    System.out.println("Invalid Product Details!");
    return;
}
        String sql = "INSERT INTO products VALUES (?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, p.productId);
            ps.setString(2, p.name);
            ps.setDouble(3, p.price);
            ps.setInt(4, p.stock);

            ps.executeUpdate();

            System.out.println("Product Added Successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void updateProduct(int id, double price, int stock) {
        if (price <= 0 || stock < 0) {

    System.out.println("Invalid Price or Stock!");
    return;
}

    String sql = "UPDATE products SET price = ?, stock = ? WHERE product_id = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setDouble(1, price);
        ps.setInt(2, stock);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Product Updated Successfully!");
        } else {
            System.out.println("Product Not Found!");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
public void deleteProduct(int id) {

    String sql = "DELETE FROM products WHERE product_id = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Product Deleted Successfully!");
        } else {
            System.out.println("Product Not Found!");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
public Product searchProduct(int id) {

    String sql = "SELECT * FROM products WHERE product_id = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            Product p = new Product(
                rs.getInt("product_id"),
                rs.getString("name"),
                rs.getDouble("price"),
                rs.getInt("stock")
            );

            return p;
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }

    return null;
}
public static void main(String[] args) {

    ProductDAO dao = new ProductDAO();

    Product p = dao.searchProduct(101);

    if (p != null) {

        p.displayProduct();

    } else {

        System.out.println("Product Not Found!");
    }
}
}