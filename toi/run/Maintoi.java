package toi.run;

import dodat.dao.BookServiceDAO;
import dodat.dao.KhachHangDAO;
import dodat.dao.ServiceDAO;
import dodat.model.BookService;
import dodat.model.KhachHang;
import dodat.model.Service;
import dodat.run.Maindat;
import java.util.List;
import java.util.Scanner;
import toi.dao.*;
import toi.model.*;

public class Maintoi {
   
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
        System.out.println("\n===== HE THONG DANG NHAP / DANG KY =====");
        System.out.println("1. Dang nhap");
        System.out.println("2. Dang ky");
        System.out.println("0. Thoat");
        System.out.print("Chon: ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> login();
            case 2 -> register();
            case 0 -> {
                System.out.println("Thoat chuong trinh.");
                System.exit(0);
            }
            default -> System.out.println("Lua chon khong hop le!");
        }
    }

    private static void login() {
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

    private static void register() {
        System.out.println("\n===== DAY LA FORM DANG KY =====");
        System.out.print("Ten dang nhap: ");
        String username = sc.nextLine();
        System.out.print("Mat khau: ");
        String password = sc.nextLine();
        System.out.print("Ho va ten: ");
        String fullName = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("So dien thoai: ");
        String phone = sc.nextLine();

        UserDAO userDAO = new UserDAO();
        User newUser = userDAO.register(username, password, fullName, email, phone);
        
        if (newUser != null) {
            // Tự động thêm vào bangkhachhang của dodat
            KhachHangDAO khachHangDAO = new KhachHangDAO();
            KhachHang newCustomer = khachHangDAO.addKhachHangWithAutoId(fullName, phone, email, "");
            
            if (newCustomer != null) {
                System.out.println("Dang ky thanh cong! Ban da co the dang nhap.");
                newUser.setCustomerId(newCustomer.id);
                System.out.println("Khach hang ID: " + newCustomer.id);
            } else {
                System.out.println("Dang ky user thanh cong, nhung loi khi tao khach hang!");
            }
        } else {
            System.out.println("Loi dang ky! Ten dang nhap co the da ton tai.");
        }
    }

    // ========== MENU DÀNH CHO ADMIN ==========
    private static void showAdminMenu() {
        BookServiceDAO bookServiceDAO = new BookServiceDAO();
        while (true) {
            System.out.println("\n===== MENU QUAN TRI =====");
                System.out.println("1. Quan ly nhan vien");
            System.out.println("2. Quan ly phong");
            System.out.println("3. Quan ly dich vu");
            System.out.println("4. Xem tat ca dat phong/dich vu");
            System.out.println("5. Xem tat ca hoa don");
            System.out.println("0. Dang xuat");
            System.out.print("Chon: ");

            int choice = getIntInput();
                switch (choice) {
                    case 1 -> manageEmployee();
                    case 2 -> System.out.println("Chuc nang quan ly phong dang phat trien.");
                    case 3 -> Maindat.manageService();
                    case 4 -> hienThiTatCaDatDichVu(bookServiceDAO);
                    case 5 -> System.out.println("Xem tat ca hoa don dang phat trien.");
                    case 0 -> {
                        loggedUser = null;
                        System.out.println("Đã đăng xuất.");
                        return;
                    }
                    default -> System.out.println("Lua chon khong hop le! Vui long chon lai.");
                }
        }
    }

    // ========== MENU DANH CHO KHACH HANG ==========
    private static void showCustomerMenu() {
        BookServiceDAO bookServiceDAO = new BookServiceDAO();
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
                    case 1 -> System.out.println("Chuc nang xem phong trong dang phat trien.");
                    case 2 -> manageBooking();
                    case 3 -> Maindat.viewServiceList();
                    case 4 -> manageServiceBooking(bookServiceDAO);
                    case 5 -> viewMyInvoices();
                    case 0 -> {
                        loggedUser = null;
                        System.out.println("Đã đăng xuất.");
                        return;
                    }
                    default -> System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
                }
        }
    }

    // ========== CÁC HÀM GIẢ LẬP CHO KHÁCH HÀNG ==========
    private static void manageBooking() {
        System.out.println("Chuc nang dat phong (CRUD) dang phat trien.");
        // Sau này sẽ gọi BookingDAO với điều kiện user_id = loggedUser.getId()
    }

    private static void manageServiceBooking(BookServiceDAO bookServiceDAO) {
        while (true) {
            System.out.println("\n--- DAT DICH VU ---");
            System.out.println("1. Xem danh sach dich vu");
            System.out.println("2. Them dat dich vu");
            System.out.println("3. Xoa dat dich vu");
            System.out.println("4. Xem cac dat dich vu cua toi");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");

            int choice = getIntInput();
                switch (choice) {
                    case 1 -> Maindat.viewServiceList();
                    case 2 -> themDatDichVu(bookServiceDAO);
                    case 3 -> xoaDatDichVu(bookServiceDAO);
                    case 4 -> hienThiDatDichVuCuaToi(bookServiceDAO);
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
                }
        }
    }

    private static void themDatDichVu(BookServiceDAO bookServiceDAO) {
        ServiceDAO serviceDAO = new ServiceDAO();
        int customerId = getCurrentCustomerId();
        if (customerId <= 0) {
            System.out.println("Tai khoan nay chua duoc lien ket voi khach hang. Hay tao bangkhachhang truoc.");
            return;
        }
        System.out.print("Nhap ID dich vu muon dat: ");
        int serviceId = getIntInput();
        Service service = serviceDAO.getServiceById(serviceId);
        if (service == null) {
            System.out.println("Khong tim thay dich vu nay.");
            return;
        }

        System.out.print("Nhap so luong dat: ");
        int quantity = getIntInput();
        if (quantity <= 0) {
            System.out.println("So luong phai lon hon 0.");
            return;
        }

        if (bookServiceDAO.addBooking(customerId, serviceId, quantity)) {
            System.out.println("Dat dich vu thanh cong!");
            System.out.println("Thanh tien = " + quantity + " * " + service.getGia() + " = " + (quantity * service.getGia()));
        } else {
            System.out.println("Dat dich vu that bai. Kiem tra so luong con lai hoac du lieu.");
        }
    }

    private static void xoaDatDichVu(BookServiceDAO bookServiceDAO) {
        int customerId = getCurrentCustomerId();
        if (customerId <= 0) {
            System.out.println("Tai khoan nay chua duoc lien ket voi khach hang.");
            return;
        }
        System.out.print("Nhap ID dat dich vu can xoa: ");
        int bookingId = getIntInput();
        if (bookServiceDAO.deleteBooking(bookingId, customerId)) {
            System.out.println("Xoa dat dich vu thanh cong va da cap nhat lai so luong dich vu.");
        } else {
            System.out.println("Xoa that bai. Vui long kiem tra ID.");
        }
    }

    private static void hienThiDatDichVuCuaToi(BookServiceDAO bookServiceDAO) {
        int customerId = getCurrentCustomerId();
        if (customerId <= 0) {
            System.out.println("Tai khoan nay chua duoc lien ket voi khach hang.");
            return;
        }
        ServiceDAO serviceDAO = new ServiceDAO();
        List<BookService> list = bookServiceDAO.getBookingsByCustomerId(customerId);
        if (list.isEmpty()) {
            System.out.println("Ban chua dat dich vu nao.");
            return;
        }

        System.out.println("ID | customer_id | name | service | quantity | time | thanh_tien");
        for (BookService booking : list) {
            Service service = serviceDAO.getServiceById(booking.getServiceId());
            String serviceName = service != null ? service.getTenDichVu() : ("service_id=" + booking.getServiceId());
            System.out.println(booking.getId() + " | " + booking.getCustomerId() + " | " + booking.getName() + " | " + serviceName + " | " + booking.getQuantity() + " | " + booking.getTime() + " | " + booking.getThanhTien());
        }
    }

    private static void hienThiTatCaDatDichVu(BookServiceDAO bookServiceDAO) {
        ServiceDAO serviceDAO = new ServiceDAO();
        List<BookService> list = bookServiceDAO.getAllBookings();
        if (list.isEmpty()) {
            System.out.println("Chua co dat dich vu nao.");
            return;
        }

        System.out.println("ID | customer_id | name | service | quantity | time | thanh_tien");
        for (BookService booking : list) {
            Service service = serviceDAO.getServiceById(booking.getServiceId());
            String serviceName = service != null ? service.getTenDichVu() : ("service_id=" + booking.getServiceId());
            System.out.println(booking.getId() + " | " + booking.getCustomerId() + " | " + booking.getName() + " | " + serviceName + " | " + booking.getQuantity() + " | " + booking.getTime() + " | " + booking.getThanhTien());
        }
    }

    private static KhachHang getCurrentCustomer() {
        KhachHangDAO khachHangDAO = new KhachHangDAO();
        if (loggedUser.getCustomerId() > 0) {
            KhachHang customer = khachHangDAO.getById(loggedUser.getCustomerId());
            if (customer != null) {
                return customer;
            }
        }
        KhachHang customer = khachHangDAO.getByEmailOrPhone(loggedUser.getEmail(), loggedUser.getPhone());
        if (customer != null) {
            return customer;
        }
        return khachHangDAO.getById(loggedUser.getId());
    }

    private static int getCurrentCustomerId() {
        if (loggedUser.getCustomerId() > 0) {
            return loggedUser.getCustomerId();
        }
        KhachHang customer = getCurrentCustomer();
        if (customer != null) {
            loggedUser.setCustomerId(customer.id);
            return customer.id;
        }
        return -1;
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
                case 1 -> themNhanVien(sc, dao);
                case 2 -> hienThi(dao);
                case 3 -> capNhat(sc, dao);
                case 4 -> xoa(dao);
                case 0 -> {
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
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

    private static void xoa(NhanVienDAO dao) {
        System.out.print("ID cần xóa: ");
        int id = getIntInput();
        dao.deleteNhanVien(id);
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

    public static void mainMenu() {
        while (true) {
            System.out.println("\n--- MENU CHINH ---");
            System.out.println("1. Quan ly khach hang");
            System.out.println("2. Quan ly dich vu");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int choice = Integer.parseInt(Maintoi.sc.nextLine());

            switch (choice) {
                case 1 -> Maindat.manageKhachHang();
                case 2 -> Maindat.manageService();
                case 0 -> {
                    System.out.println("Thoat chuong trinh.");
                    return;
                }
                default -> System.out.println("Lua chon khong hop le! Vui long chon lai.");
            }
        }
    }
}

