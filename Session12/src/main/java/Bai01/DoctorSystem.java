package Bai01;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class DoctorSystem {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã:");
        String doctorCode = sc.nextLine();
        System.out.print("Nhập mật khẩu: ");
        String password = sc.nextLine();
        Connection conn = DBContext.getConnection();
        if (conn != null) {
            boolean result = login(conn, doctorCode, password);
            if (result) {
                System.out.println("Thành công");
            } else {
                System.out.println("Khng thành công");
            }
        }
    }
    public static boolean login(Connection conn, String doctorCode, String password) {
        String sql = "SELECT 1 FROM doctors WHERE doctor_code = ? AND password = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, doctorCode);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
