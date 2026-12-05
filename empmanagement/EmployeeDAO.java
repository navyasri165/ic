
import java.sql.*;

public class EmployeeDAO {

    // 1. INSERT employee
    public void insertEmployee(Employee emp) {

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, emp.getEmployeeId());
            ps.setString(2, emp.getEmployeeName());
            ps.setString(3, emp.getDesignation());
            ps.setDouble(4, emp.getSalary());
            ps.setString(5, emp.getDepartment());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee inserted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. SELECT employee using ID
    public Employee getEmployeeById(int employeeId) {

        String sql = "SELECT * FROM employees WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Employee emp = new Employee(
                    rs.getInt("employeeId"),
                    rs.getString("employeeName"),
                    rs.getString("designation"),
                    rs.getDouble("salary"),
                    rs.getString("department")
                );

                return emp;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // 3. UPDATE salary using employee ID and new salary
    public void updateSalary(int employeeId, double newSalary) {

        String sql = "UPDATE employees SET salary = ? WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. UPDATE salary using percentage increment
    public void updateSalary(int employeeId, double percentage,
                             boolean isPercentage) {

        if (!isPercentage || percentage < 0) {
            System.out.println("Invalid percentage!");
            return;
        }

        String sql = "UPDATE employees SET salary = salary + (salary * ? / 100) "
                   + "WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, percentage);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary incremented by "
                                   + percentage + "% successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
