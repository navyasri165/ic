
import java.sql.*;

public class ProductDAO implements ProductOperations {

    // 1. INSERT PRODUCT
    @Override
    public void addProduct(Product product) {

        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getCategory());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getStockQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Added Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. DISPLAY ALL PRODUCTS
    @Override
    public void viewProducts() {

        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("\nProduct ID: " +
                        rs.getInt("productId"));

                System.out.println("Product Name: " +
                        rs.getString("productName"));

                System.out.println("Category: " +
                        rs.getString("category"));

                System.out.println("Price: " +
                        rs.getDouble("price"));

                System.out.println("Stock: " +
                        rs.getInt("stockQuantity"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. SEARCH PRODUCT
    @Override
    public void searchProduct(int productId) {

        String sql = "SELECT * FROM products WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("Product ID: " +
                            rs.getInt("productId"));

                    System.out.println("Name: " +
                            rs.getString("productName"));

                    System.out.println("Category: " +
                            rs.getString("category"));

                    System.out.println("Price: " +
                            rs.getDouble("price"));

                    System.out.println("Stock: " +
                            rs.getInt("stockQuantity"));

                } else {
                    System.out.println("Product Not Found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. UPDATE PRODUCT
    @Override
    public void updateProduct(Product product) {

        String sql = "UPDATE products SET productName=?, " +
                "category=?, price=?, stockQuantity=? " +
                "WHERE productId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStockQuantity());
            ps.setInt(5, product.getProductId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Updated Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. DELETE PRODUCT
    @Override
    public void deleteProduct(int productId) {

        String sql = "DELETE FROM products WHERE productId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 6. DISPLAY LOW STOCK PRODUCTS
    @Override
    public void viewLowStockProducts() {

        String sql = "SELECT * FROM products WHERE stockQuantity < 10";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nProduct ID: " +
                        rs.getInt("productId"));

                System.out.println("Product Name: " +
                        rs.getString("productName"));

                System.out.println("Stock Quantity: " +
                        rs.getInt("stockQuantity"));
            }

            if (!found) {
                System.out.println("No Low Stock Products!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
