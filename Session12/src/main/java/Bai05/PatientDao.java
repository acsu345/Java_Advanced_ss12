package Bai05;

import java.sql.*;
import java.util.Scanner;

public class PatientDao {
    public static void listPatients() {
        String sql = "SELECT id, name, age, department FROM patients";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("department")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void addPatient(String name, int age,
                                  String department, String disease, int days) {
        String sql = "INSERT INTO patients(name, age, department, disease, admission_days) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, department);
            ps.setString(4, disease);
            ps.setInt(5, days);
            ps.executeUpdate();
            System.out.println("Tiep nhan benh nhan thanh cong!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void updateDisease(int id, String disease) {

        String sql = "UPDATE patients SET disease = ? WHERE id = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, disease);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Cap nhat benh an thanh cong!");
            else
                System.out.println("Khong tim thay benh nhan!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void dischargePatient(int id) {

        String sql = "{call CALCULATE_DISCHARGE_FEE(?, ?)}";
        try (Connection conn = DBContext.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setInt(1, id);
            cs.registerOutParameter(2, Types.DECIMAL);
            cs.execute();
            double fee = cs.getDouble(2);
            if (fee > 0)
                System.out.println("Tong vien phi: " + fee + " VND");
            else
                System.out.println("Khong tim thay benh nhan!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}