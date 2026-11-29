    public void displayPatients() {

        String sql = "SELECT * FROM patients";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("----------------------");

                System.out.println("Patient ID: " + rs.getInt("patientId"));
                System.out.println("Name: " + rs.getString("patientName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor: " + rs.getString("doctorName"));
                System.out.println("Fee: " + rs.getDouble("consultationFee"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }