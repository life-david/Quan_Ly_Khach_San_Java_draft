package toi.run;

import dodat.dao.KhachHangDAO;
import dodat.model.KhachHang;
import java.util.List;
import java.util.Scanner;
import toi.dao.*;
import toi.model.*;

public class Main {
   
    public static User loggedUser = null;  // lưu người dùng đã đăng nhập
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("DANG CHAY MAIN MOI");
        while (true) {
            if (loggedUser == null) {
                showLoginMenu();
            } else {
                // Sau khi đăng nhập, hiển thị menu theo quyền
                if (loggedUser.getType().equals("admin")) {
                    showAdminMenu();
                } else {
                    showCustomerMenu();
                }
            }
        }
    }

    // ========== MENU ĐĂNG NHẬP ==========
    private static void showLoginMenu() {
        System.out.println("\n===== DANG NHAP HE THONG =====");
        System.out.print("Ten dang nhap: ");
        String username = sc.nextLine();
        System.out.print("Mat khau: ");
        String password = sc.nextLine();

        UserDAO userDAO = new UserDAO();
        User user = userDAO.login(username, password);
        if (user != null) {
            loggedUser = user;
            System.out.println("Dang nhap thanh cong! Chao " + user.getFullName());
        } else {
            System.out.println("Sai ten dang nhap hoac mat khau!");
        }
    }

    // ========== MENU DÀNH CHO ADMIN ==========
    private static void showAdminMenu() {
        while (true) {
            System.out.println("\n===== MENU QUAN TRI =====");
            System.out.println("1. Quan ly nhan vien (CRUD)");
            System.out.println("2. Quan ly phong");
            System.out.println("3. Quan ly dich vu");
            System.out.println("4. Xem tat ca dat phong/dich vu");
            System.out.println("5. Xem tat ca hoa don");
            System.out.println("6. Quan ly khach hang");
            System.out.println("0. Dang xuat");
            System.out.print("Chon: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    manageEmployee(); // gọi lại chức năng quản lý nhân viên cũ
                    break;
                case 2:
                    System.out.println("Chuc nang quan ly phong dang phat trien.");
                    break;
                case 3:
                    System.out.println("Chuc nang quan ly dich vu dang phat trien.");
                    break;
                case 4:
                    System.out.println("Xem tat ca dat phong/dich vu dang phat trien.");
                    break;
                case 5:
                    System.out.println("Xem tat ca hoa don dang phat trien.");
                    break;
                case 6:
                    manageKhachHang();
                    break;
                case 0:
                    loggedUser = null;
                    System.out.println("Đã đăng xuất.");
                    return;
                default:
                    System.out.println("Lua chon khong hop le! Vui long chon lai.");
            }
        }
    }

    // ========== MENU DANH CHO KHACH HANG ==========
    private static void showCustomerMenu() {
        while (true) {
            System.out.println("\n===== MENU KHACH HANG =====");
            System.out.println("1. Xem danh sach phong trong");
            System.out.println("2. Dat phong (CRUD)");
            System.out.println("3. Xem danh sach dich vu");
            System.out.println("4. Dat dich vu (them/xoa)");
            System.out.println("5. Xem hoa don cua toi");
            System.out.println("0. Dang xuat");
            System.out.print("Chọn: ");

            int choice = getIntInput();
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
                    loggedUser = null;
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
        // Sau này sẽ gọi BookingDAO với điều kiện user_id = loggedUser.getId()
    }

    private static void manageServiceBooking() {
        System.out.println("Chuc nang dat dich vu (them/xoa) dang phat trien.");
        // Sau này sẽ gọi ServiceDAO và BookingDAO
    }

    private static void viewMyInvoices() {
        System.out.println("Chuc nang xem hoa don cua toi dang phat trien.");
        // Sau này sẽ gọi InvoiceDAO với điều kiện user_id = loggedUser.getId()
    }

    // ========== GIỮ LẠI CHỨC NĂNG QUẢN LÝ NHÂN VIÊN CŨ ==========
    private static void manageEmployee() {
        NhanVienDAO dao = new NhanVienDAO();
        while (true) {
            System.out.println("\n--- QUAN LY NHAN VIEN ---");
            System.out.println("1. Them nhan vien");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Cap nhat nhan vien");
            System.out.println("4. Xoa nhan vien");
            System.out.println("0. Quay lai");
            System.out.print("Chọn: ");
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    themNhanVien(sc, dao);
                    break;
                case 2:
                    hienThi(dao);
                    break;
                case 3:
                    capNhat(sc, dao);
                    break;
                case 4:
                    xoa(sc, dao);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        }
    }

    // Các hàm hỗ trợ quản lý nhân viên (giữ nguyên từ code cũ)
    private static void themNhanVien(Scanner sc, NhanVienDAO dao) {
        System.out.print("Ten: ");
        String name = sc.nextLine();
        System.out.print("Nam sinh: ");
        int year = getIntInput();
        System.out.print("SDT: ");
        String sdt = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Chuc vu: ");
        String chucvu = sc.nextLine();
        NhanVien nv = new NhanVien(0, name, year, sdt, email, chucvu);
        dao.addNhanVien(nv);
    }

    private static void hienThi(NhanVienDAO dao) {
        List<NhanVien> list = dao.getAll();
        if (list.isEmpty()) {
            System.out.println("Danh sach nhan vien trong.");
        } else {
            for (NhanVien nv : list) {
                System.out.println(nv.id + " | " + nv.name + " | " + nv.year + " | " + nv.sdt + " | " + nv.email + " | " + nv.chucvu);
            }
        }
    }

    private static void capNhat(Scanner sc, NhanVienDAO dao) {
        System.out.print("ID can sua: ");
        int id = getIntInput();
        System.out.print("Ten moi: ");
        String name = sc.nextLine();
        System.out.print("Nam sinh moi: ");
        int year = getIntInput();
        System.out.print("SDT moi: ");
        String sdt = sc.nextLine();
        System.out.print("Email moi: ");
        String email = sc.nextLine();
        System.out.print("Chuc vu moi: ");
        String chucvu = sc.nextLine();
        NhanVien nv = new NhanVien(id, name, year, sdt, email, chucvu);
        dao.updateNhanVien(nv);
    }

    private static void xoa(Scanner sc, NhanVienDAO dao) {
        System.out.print("ID cần xóa: ");
        int id = getIntInput();
        dao.deleteNhanVien(id);
    }

    // ========== CHUC NANG QUAN LY KHACH HANG ==========
    public static void manageKhachHang() {
        KhachHangDAO dao = new KhachHangDAO();
        while (true) {
            System.out.println("\n--- QUAN LY KHACH HANG ---");
            System.out.println("1. Them khach hang");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Cap nhat khach hang");
            System.out.println("4. Xoa khach hang");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    themKhachHang(sc, dao);
                    break;
                case 2:
                    hienThiKhachHang(dao);
                    break;
                case 3:
                    capNhatKhachHang(sc, dao);
                    break;
                case 4:
                    xoaKhachHang(sc, dao);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le! Vui long chon lai.");
            }
        }
    }

    // Cac ham ho tro quan ly khach hang
    private static void themKhachHang(Scanner sc, KhachHangDAO dao) {
        System.out.print("Ten: ");
        String name = sc.nextLine();
        System.out.print("SDT: ");
        String sdt = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Quoc tich: ");
        String quoctich = sc.nextLine();
        KhachHang kh = new KhachHang(0, name, sdt, email, quoctich);
        dao.addKhachHang(kh);
    }

    private static void hienThiKhachHang(KhachHangDAO dao) {
        List<KhachHang> list = dao.getAll();
        if (list.isEmpty()) {
            System.out.println("Danh sach khach hang trong.");
        } else {
            for (KhachHang kh : list) {
                System.out.println(kh.id + " | " + kh.name + " | " + kh.sdt + " | " + kh.email + " | " + kh.quoctich);
            }
        }
    }

    private static void capNhatKhachHang(Scanner sc, KhachHangDAO dao) {
        System.out.print("ID can sua: ");
        int id = getIntInput();
        System.out.print("Ten moi: ");
        String name = sc.nextLine();
        System.out.print("SDT moi: ");
        String sdt = sc.nextLine();
        System.out.print("Email moi: ");
        String email = sc.nextLine();
        System.out.print("Quoc tich moi: ");
        String quoctich = sc.nextLine();
        KhachHang kh = new KhachHang(id, name, sdt, email, quoctich);
        dao.updateKhachHang(kh);
    }

    private static void xoaKhachHang(Scanner sc, KhachHangDAO dao) {
        System.out.print("ID can xoa: ");
        int id = getIntInput();
        dao.deleteKhachHang(id);
    }

    public static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Vui long nhap so hop le: ");
            }
        }
    }
}