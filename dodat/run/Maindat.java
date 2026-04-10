package dodat.run;

import dodat.dao.KhachHangDAO;
import dodat.dao.ServiceDAO;
import dodat.model.KhachHang;
import dodat.model.Service;
import java.util.List;
import java.util.Scanner;

public class Maindat {

    private static final Scanner sc = new Scanner(System.in);

    public static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Vui long nhap so hop le: ");
            }
        }
    }

    public static void manageKhachHang() {
        KhachHangDAO dao = new KhachHangDAO();
        while (true) {
            System.out.println("\n--- QUAN LY KHACH HANG ---");
            System.out.println("1. Hien thi danh sach");
            System.out.println("2. Cap nhat khach hang");
            System.out.println("3. Xoa khach hang");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            int choice = getIntInput();

            switch (choice) {
                case 1 -> hienThiKhachHang(dao);
                case 2 -> capNhatKhachHang(dao);
                case 3 -> xoaKhachHang(dao);
                case 0 -> {
                    return;
                }
                default -> System.out.println("Lua chon khong hop le! Vui long chon lai.");
            }
        }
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

    private static void capNhatKhachHang(KhachHangDAO dao) {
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

    private static void xoaKhachHang(KhachHangDAO dao) {
        System.out.print("ID can xoa: ");
        int id = getIntInput();
        dao.deleteKhachHang(id);
    }

    public static void manageService() {
        ServiceDAO dao = new ServiceDAO();
        while (true) {
            System.out.println("\n--- QUAN LY DICH VU ---");
            System.out.println("1. Them dich vu");
            System.out.println("2. Hien thi danh sach dich vu");
            System.out.println("3. Cap nhat dich vu");
            System.out.println("4. Xoa dich vu");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            int choice = getIntInput();

            switch (choice) {
                case 1 -> themDichVu(dao);
                case 2 -> hienThiDichVu(dao);
                case 3 -> capNhatDichVu(dao);
                case 4 -> xoaDichVu(dao);
                case 0 -> {
                    return;
                }
                default -> System.out.println("Lua chon khong hop le! Vui long chon lai.");
            }
        }
    }

    private static void themDichVu(ServiceDAO dao) {
        System.out.print("Ten dich vu: ");
        String tenDichVu = sc.nextLine();
        System.out.print("Loai: ");
        String loai = sc.nextLine();
        System.out.print("Gia: ");
        double gia = Double.parseDouble(sc.nextLine());
        System.out.print("Don vi: ");
        String donVi = sc.nextLine();
        System.out.print("So luong: ");
        int soluong = Integer.parseInt(sc.nextLine());

        Service service = new Service(0, tenDichVu, loai, gia, donVi, soluong);
        if (dao.addService(service)) {
            System.out.println("Them dich vu thanh cong!");
        } else {
            System.out.println("Them dich vu that bai!");
        }
    }

    private static void hienThiDichVu(ServiceDAO dao) {
        List<Service> list = dao.getAllServices();
        if (list.isEmpty()) {
            System.out.println("Danh sách dịch vụ trống.");
        } else {
            System.out.println("ID | Tên Dịch Vụ | Loại | Giá | Đơn Vị | Số Lượng");
            for (Service service : list) {
                int soLuong = service.getSoLuong(); // Assuming getSoLuong() exists in Service class
                System.out.println(service.getId() + " | " + service.getTenDichVu() + " | " + service.getLoai() + " | " + service.getGia() + " | " + service.getDonVi() + " | " + soLuong);
            }
        }
    }

    public static void viewServiceList() {
        ServiceDAO dao = new ServiceDAO();
        hienThiDichVu(dao);
    }

    private static void capNhatDichVu(ServiceDAO dao) {
        System.out.print("Nhap ID dich vu can cap nhat: ");
        int id = getIntInput();
        System.out.print("Ten dich vu moi: ");
        String tenDichVu = sc.nextLine();
        System.out.print("Loai moi: ");
        String loai = sc.nextLine();
        System.out.print("Gia moi: ");
        double gia = Double.parseDouble(sc.nextLine());
        System.out.print("Don vi moi: ");
        String donVi = sc.nextLine();
        System.out.print("So luong moi: ");
        int soluong = Integer.parseInt(sc.nextLine());

        Service service = new Service(id, tenDichVu, loai, gia, donVi, soluong);
        if (dao.updateService(service)) {
            System.out.println("Cap nhat dich vu thanh cong!");
        } else {
            System.out.println("Cap nhat dich vu that bai!");
        }
    }

    private static void xoaDichVu(ServiceDAO dao) {
        System.out.print("Nhap ID dich vu can xoa: ");
        int id = getIntInput();
        if (dao.deleteService(id)) {
            System.out.println("Xoa dich vu thanh cong!");
        } else {
            System.out.println("Xoa dich vu that bai!");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main method added to resolve compact source file issue.");
    }
}
