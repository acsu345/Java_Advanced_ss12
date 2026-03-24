package Bai06;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== QUAN LY THUOC =====");
            System.out.println("1. Cap nhat ton kho");
            System.out.println("2. Tim thuoc theo khoang gia");
            System.out.println("3. Tinh tong tien don thuoc");
            System.out.println("4. Thong ke doanh thu theo ngay");
            System.out.println("5. Thoat");
            System.out.print("Chon: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Nhap ID thuoc: ");
                    int id = sc.nextInt();
                    System.out.print("So luong them: ");
                    int qty = sc.nextInt();
                    MedicineDAO.updateMedicineStock(id, qty);
                    break;

                case 2:
                    System.out.print("Gia thap nhat: ");
                    double min = sc.nextDouble();
                    System.out.print("Gia cao nhat: ");
                    double max = sc.nextDouble();
                    MedicineDAO.findMedicinesByPriceRange(min, max);
                    break;

                case 3:
                    System.out.print("Nhap ID don thuoc: ");
                    int pid = sc.nextInt();
                    MedicineDAO.calculatePrescriptionTotal(pid);
                    break;

                case 4:
                    System.out.print("Nhap ngay (yyyy-MM-dd): ");
                    String date = sc.nextLine();
                    MedicineDAO.getDailyRevenue(date);
                    break;

                case 5:
                    System.out.println("Thoat chuong trinh.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 5);

        sc.close();
    }
}