    public void updateDoctor(int id, String doctorName) {

        String sql = "UPDATE patients SET doctorName = ? WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, doctorName);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor assignment updated!");
            } else {
                System.out.println("Patient not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }