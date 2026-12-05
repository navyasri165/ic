    public void searchPatient(int id) {

        String sql = "SELECT * FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("Patient Found!");
                    System.out.println("ID: " + rs.getInt("patientId"));
                    System.out.println("Name: " + rs.getString("patientName"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Disease: " + rs.getString("disease"));
                    System.out.println("Doctor: " + rs.getString("doctorName"));
                    System.out.println("Fee: " + rs.getDouble("consultationFee"));

                } else {
                    System.out.println("Patient not found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }