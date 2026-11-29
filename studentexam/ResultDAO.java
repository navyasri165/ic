import java.sql.*;

public class ResultDAO implements ResultOperations {

    // 1. INSERT RESULT
    @Override
    public void insertResult(StudentResult student) {

        String sql = "INSERT INTO exam_results " +
                     "(studentId, studentName, subject, marks, result) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getStudentName());
            ps.setString(3, student.getSubject());
            ps.setInt(4, student.getMarks());
            ps.setString(5, student.getResult());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Result Inserted Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. RETRIEVE RESULTS USING STUDENT ID
    @Override
    public void retrieveResults(int studentId) {

        String sql = "SELECT * FROM exam_results WHERE studentId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Result ID: " + rs.getInt("resultId"));
                System.out.println("Student ID: " + rs.getInt("studentId"));
                System.out.println("Name: " + rs.getString("studentName"));
                System.out.println("Subject: " + rs.getString("subject"));
                System.out.println("Marks: " + rs.getInt("marks"));
                System.out.println("Result: " + rs.getString("result"));

                System.out.println("-----------------------");
            }

            if (!found) {
                System.out.println("No Results Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. UPDATE MARKS
    @Override
    public void updateMarks(int resultId, int newMarks) {

        if (newMarks < 0 || newMarks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        String sql = "UPDATE exam_results SET marks = ?, result = ? " +
                     "WHERE resultId = ?";

        String status = newMarks >= 40 ? "Pass" : "Fail";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, newMarks);
            ps.setString(2, status);
            ps.setInt(3, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks Updated Successfully!");
            } else {
                System.out.println("Result ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. DISPLAY STUDENTS WHO SCORED ABOVE 80
    public void displayAbove80() {

        String sql = "SELECT * FROM exam_results WHERE marks > 80";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                    rs.getString("studentName") +
                    " - " + rs.getString("subject") +
                    " - " + rs.getInt("marks")
                );
            }

            if (!found) {
                System.out.println("No students scored above 80.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. CALCULATE AVERAGE MARKS
    public void displayAverageMarks() {

        String sql = "SELECT AVG(marks) AS averageMarks FROM exam_results";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println(
                    "Average Marks: " + rs.getDouble("averageMarks")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 6. DISPLAY HIGHEST MARKS
    public void displayHighestMarks() {

        String sql = "SELECT MAX(marks) AS highestMarks FROM exam_results";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println(
                    "Highest Marks: " + rs.getInt("highestMarks")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}