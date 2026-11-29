import java.sql.*;

public class OrderDAO {

    // 1. INSERT CUSTOMER
    public void addCustomer(Customer c) {

        String sql = "INSERT INTO customers VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getCustomerName());
            ps.setString(3, c.getEmail());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer inserted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. INSERT PRODUCT
    public void addProduct(Product p) {

        String sql = "INSERT INTO products VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setDouble(3, p.getPrice());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product inserted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. INSERT ORDER
    public void addOrder(Order o) {

        String sql = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, o.getOrderId());

            ps.setInt(2, o.getCustomer().getCustomerId());

            ps.setInt(3, o.getProduct().getProductId());

            ps.setInt(4, o.getQuantity());

            ps.setDouble(5, o.getTotalAmount());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Order placed successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. DISPLAY ORDERS USING JOIN
    public void displayOrders() {

        String sql = "SELECT " +
                     "o.orderId, " +
                     "c.customerName, " +
                     "p.productName, " +
                     "o.quantity, " +
                     "o.totalAmount " +
                     "FROM orders o " +
                     "JOIN customers c ON o.customerId = c.customerId " +
                     "JOIN products p ON o.productId = p.productId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("-----------------------------");

                System.out.println("Order ID: " +
                    rs.getInt("orderId"));

                System.out.println("Customer Name: " +
                    rs.getString("customerName"));

                System.out.println("Product Name: " +
                    rs.getString("productName"));

                System.out.println("Quantity: " +
                    rs.getInt("quantity"));

                System.out.println("Total Amount: " +
                    rs.getDouble("totalAmount"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}