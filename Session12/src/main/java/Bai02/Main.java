package Bai02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ID benh nhan: ");
        int patientId = sc.nextInt();
        System.out.print("Nhap nhiet do: ");
        double temperature = sc.nextDouble();
        System.out.print("Nhap nhip tim: ");
        int heartRate = sc.nextInt();
        boolean result = VitalsDao.updateVitals(patientId, temperature, heartRate);
        if (result) {
            System.out.println("Cap nhat thanh cong");
        } else {
            System.out.println("Khong tim thay");
        }
        sc.close();
    }
}
