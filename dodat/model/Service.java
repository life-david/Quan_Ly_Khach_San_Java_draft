package dodat.model;

public class Service {
    private int id;
    private String tenDichVu;
    private String loai;
    private double gia;
    private String donVi;
    private int soluong; // New field for quantity

    // Constructor
    public Service(int id, String tenDichVu, String loai, double gia, String donVi,  int soluong) {
        this.id = id;
        this.tenDichVu = tenDichVu;
        this.loai = loai;
        this.gia = gia;
        this.donVi = donVi;
        this.soluong = soluong;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenDichVu() {
        return tenDichVu;
    }

    public void setTenDichVu(String tenDichVu) {
        this.tenDichVu = tenDichVu;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public String getDonVi() {
        return donVi;
    }

    public void setDonVi(String donVi) {
        this.donVi = donVi;
    }


    public int getSoLuong() {
        return soluong;
    }
    public void setSoLuong(int soluong) {
        this.soluong = soluong;
    }
    @Override
    public String toString() {
        return "Service{" +
                "id=" + id +
                ", tenDichVu='" + tenDichVu + '\'' +
                ", loai='" + loai + '\'' +
                ", gia=" + gia +
                ", donVi='" + donVi + '\'' +
                ", soluong=" + soluong +
                '}';
    }
}