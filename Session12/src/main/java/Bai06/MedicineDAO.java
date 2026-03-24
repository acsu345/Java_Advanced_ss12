package Bai06;

import java.sql.*;

public class MedicineDAO {
    public static void updateMedicineStock(int id, int addedQuantity) {

        String sql = "UPDATE medicines SET stock = stock + ? WHERE id = ?";

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, addedQuantity);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Cap nhat ton kho thanh cong!");
            else
                System.out.println("Khong tim thay thuoc!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void findMedicinesByPriceRange(double min, double max) {

        String sql = "SELECT * FROM medicines WHERE price BETWEEN ? AND ?";

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, min);
            ps.setDouble(2, max);

            ResultSet rs = ps.executeQuery();

            System.out.println("Danh sach thuoc:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDouble("price") + " | " +
                                rs.getInt("stock")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void calculatePrescriptionTotal(int id) {

        String sql = "{call CalculatePrescriptionTotal(?, ?)}";

        try (Connection conn = DBContext.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, id);
            cs.registerOutParameter(2, Types.DECIMAL);

            cs.execute();

            double total = cs.getDouble(2);

            System.out.println("Tong tien don thuoc: " + total);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getDailyRevenue(String date) {
        String sql = "{call GetDailyRevenue(?, ?)}";
        try (Connection conn = DBContext.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setDate(1, java.sql.Date.valueOf(date));
            cs.registerOutParameter(2, Types.DECIMAL);

            cs.execute();

            double revenue = cs.getDouble(2);

            System.out.println("Doanh thu ngay " + date + ": " + revenue);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
