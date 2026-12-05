import java.sql.*;

public class BankAccountDAO {

    // 1. INSERT ACCOUNT
    public boolean insertAccount(BankAccount account) {

        String sql = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, account.getAccountType());
            ps.setDouble(4, account.getBalance());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // 2. SELECT ACCOUNT BY ID
    public BankAccount getAccountById(int accountId) {

        String sql = "SELECT * FROM bank_accounts WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String type = rs.getString("accountType");

                int id = rs.getInt("accountId");
                String name = rs.getString("customerName");
                double balance = rs.getDouble("balance");

                if (type.equalsIgnoreCase("Savings")) {
                    return new SavingsAccount(id, name, balance);
                } else if (type.equalsIgnoreCase("Current")) {
                    return new CurrentAccount(id, name, balance);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // 3. DEPOSIT MONEY
    public boolean deposit(int accountId, double amount) {

        if (amount <= 0) {
            return false;
        }

        String sql = "UPDATE bank_accounts SET balance = balance + ? WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // 4. WITHDRAW MONEY
    public boolean withdraw(int accountId, double amount) {

        if (amount <= 0) {
            return false;
        }

        String sql = "UPDATE bank_accounts SET balance = balance - ? WHERE accountId = ? AND balance >= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            ps.setDouble(3, amount);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}