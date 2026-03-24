package Bai02;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class VitalsDao {
    public static boolean updateVitals(int patientId, double temperature, int heartRate) {
        String sql = "UPDATE vitals SET temperature = ?, heart_rate = ? WHERE p_id = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, temperature);
            ps.setInt(2, heartRate);
            ps.setInt(3, patientId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
