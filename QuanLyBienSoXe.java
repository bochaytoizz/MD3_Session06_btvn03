package session6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class QuanLyBienSoXe {

    // TẠO DANH SÁCH LƯU BIỂN SỐ XE
    static ArrayList <String> licensePlates = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n******************QUẢN LÝ BIỂN SỐ XE****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = sc.nextInt();
            sc.nextLine(); // tránh lỗi trôi lệnh

            switch (choice) {

                case 1:
                    addLicensePlates(sc);
                    break;

                case 2:
                    displayLicensePlates();
                    break;

                case 3:
                    searchExact(sc);
                    break;

                case 4:
                    searchByProvince(sc);
                    break;

                case 5:
                    sortLicensePlates();
                    break;

                case 6:
                    System.out.println("Thoát chương trình...");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }


    }

    // THÊM BIỂN SỐ XE
    public static void addLicensePlates(Scanner sc) {
        System.out.println("Nhập số lượng biển cần thêm: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập biển số thứ "+ (i+1) +": ");
            String place = sc.nextLine();
            licensePlates.add(place);
        }
        System.out.println("Thêm thành công!");
    }

    // HIỂN THỊ DANH SÁCH
    public static void displayLicensePlates() {
        if (licensePlates.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.println("Danh sách biển số:");
        for (String plate : licensePlates){
            System.out.print(plate);
        }
    }

    // TÌM KIẾM CHÍNH XÁC
    public static void searchExact(Scanner sc) {
        System.out.print("Nhập vào biển số cần tìm: ");
        String input = sc.nextLine();

        if (licensePlates.contains(input)) {
            System.out.println("Có biển số trong danh sách!");
        } else {
            System.out.println("Không tìm thấy biển số trong danh sách!");
        }
    }

    // TÌM THEO MÃ TỈNH
    public static void searchByProvince(Scanner sc) {
        System.out.print("Nhập mã tỉnh cần tìm (VD: 30): ");
        String provinceCode = sc.nextLine();

        boolean found = false;

        for (String plate : licensePlates){

            // lấy 2 ký tự đầu của biển
            String code = plate.substring(0,2);

            if (code.equals(provinceCode)) {
                System.out.println("Có tìm thấy biển: "+plate);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy biển số nào thuộc tỉnh này!");
        }

    }

    // Sắp xếp tăng dần
    public static void sortLicensePlates() {
        Collections.sort(licensePlates);
        System.out.println("Đã sắp xếp tăng dần!");
    }


}
