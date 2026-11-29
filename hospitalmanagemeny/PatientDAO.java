import java.sql.*;

public class PatientDAO {

    public void addPatient(Patient p) {

        String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient registered successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }