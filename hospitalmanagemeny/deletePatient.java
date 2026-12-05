    public void deletePatient(int id) {

        String sql = "DELETE FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient deleted successfully!");
            } else {
                System.out.println("Patient not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}