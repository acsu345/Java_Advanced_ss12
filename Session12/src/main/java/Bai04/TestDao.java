package Bai04;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TestDao {
    public static void insertBulkTests() {
        String sql = "INSERT INTO blood_tests(patient_id, hemoglobin, white_blood_cells, platelets) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            long start = System.currentTimeMillis();
            for (int i = 1; i <= 1000; i++) {
                ps.setInt(1, i);
                ps.setDouble(2, 13.5);
                ps.setDouble(3, 7000);
                ps.setDouble(4, 250000);
                ps.executeUpdate();
            }
            long end = System.currentTimeMillis();
            System.out.println("Nhap 1000 ban ghi thanh cong!");
            System.out.println("Thoi gian thuc thi: " + (end - start) + " ms");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
