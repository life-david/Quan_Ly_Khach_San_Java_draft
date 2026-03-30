package dodat.run;

import java.util.Scanner;

public class Main {
   
    private static Scanner sc = new Scanner(System.in);

    // ========== CHUC NANG QUAN LY KHACH HANG ==========
    public static void manageKhachHang() {
        toi.run.Main.manageKhachHang();
    }

    // ========== MENU DANH CHO KHACH HANG ==========
    public static void showCustomerMenu() {
        while (true) {
            System.out.println("\n===== MENU KHACH HANG =====");
            System.out.println("1. Xem danh sach phong trong");
            System.out.println("2. Dat phong (CRUD)");
            System.out.println("3. Xem danh sach dich vu");
            System.out.println("4. Dat dich vu (them/xoa)");
            System.out.println("5. Xem hoa don cua toi");
            System.out.println("0. Dang xuat");
            System.out.print("Chọn: ");

            int choice = toi.run.Main.getIntInput();
            switch (choice) {
                case 1:
                    System.out.println("Chuc nang xem phong trong dang phat trien.");
                    break;
                case 2:
                    manageBooking(); // tạm thời in thông báo
                    break;
                case 3:
                    System.out.println("Chuc nang xem dich vu dang phat trien.");
                    break;
                case 4:
                    manageServiceBooking();
                    break;
                case 5:
                    viewMyInvoices();
                    break;
                case 0:
                    toi.run.Main.loggedUser = null;
                    System.out.println("Đã đăng xuất.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        }
    }

    // ========== CÁC HÀM GIẢ LẬP CHO KHÁCH HÀNG ==========
    private static void manageBooking() {
        System.out.println("Chuc nang dat phong (CRUD) dang phat trien.");
        // Sau này sẽ gọi BookingDAO với điều kiện user_id = toi.run.Main.loggedUser.getId()
    }

    private static void manageServiceBooking() {
        System.out.println("Chuc nang dat dich vu (them/xoa) dang phat trien.");
        // Sau này sẽ gọi ServiceDAO và BookingDAO
    }

    private static void viewMyInvoices() {
        System.out.println("Chuc nang xem hoa don cua toi dang phat trien.");
        // Sau này sẽ gọi InvoiceDAO với điều kiện user_id = toi.run.Main.loggedUser.getId()
    }
}
