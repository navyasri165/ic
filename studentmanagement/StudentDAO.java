import java.sql.*;
import java.util.LinkedHashSet;

public class StudentDAO {

    // Retrieve student names from MySQL
    public LinkedHashSet<String> getStudentNames() {

        LinkedHashSet<String> names = new LinkedHashSet<>();

        String sql = "SELECT student_name FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String name = rs.getString("student_name");

                names.add(name);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return names;
    }

    // Insert a new student into MySQL
    public void insertStudent(String name, String department) {

        String sql = "INSERT INTO students " +
                     "(student_id, student_name, department) " +
                     "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Student ID: ");

            // ID will be provided by Main instead in the next version.
            // This method is replaced by the overload below.

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    // Insert student using the supplied student ID
    public void insertStudent(int id, String name, String department) {

        String sql = "INSERT INTO students " +
                     "(student_id, student_name, department) " +
                     "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, department);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Inserted Successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to insert student.");
            e.printStackTrace();
        }
    }
}