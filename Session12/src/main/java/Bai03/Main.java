package Bai03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma phau thuat: ");
        int surgeryId = sc.nextInt();
        double cost = SurgeryDao.getSurgeryFee(surgeryId);
        if (cost > 0) {
            System.out.println("Tong chi phi phau thuat: " + cost + " VND");
        } else {
            System.out.println("Khong tim thay");
        }
        sc.close();
    }
}
