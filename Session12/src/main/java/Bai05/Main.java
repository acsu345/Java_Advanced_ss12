package Bai05;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== QUAN LY BENH NHAN =====");
            System.out.println("1. Danh sach benh nhan");
            System.out.println("2. Tiep nhan benh nhan moi");
            System.out.println("3. Cap nhat benh an");
            System.out.println("4. Xuat vien & tinh phi");
            System.out.println("5. Thoat");
            System.out.print("Chon: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    PatientDao.listPatients();
                    break;

                case 2:
                    System.out.print("Ten: ");
                    String name = sc.nextLine();

                    System.out.print("Tuoi: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Khoa: ");
                    String dept = sc.nextLine();

                    System.out.print("Benh ly: ");
                    String disease = sc.nextLine();

                    System.out.print("So ngay nhap vien: ");
                    int days = sc.nextInt();

                    PatientDao.addPatient(name, age, dept, disease, days);
                    break;

                case 3:
                    System.out.print("Nhap ID: ");
                    int idUpdate = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Benh ly moi: ");
                    String newDisease = sc.nextLine();

                    PatientDao.updateDisease(idUpdate, newDisease);
                    break;

                case 4:
                    System.out.print("Nhap ID benh nhan: ");
                    int idDis = sc.nextInt();
                    PatientDao.dischargePatient(idDis);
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