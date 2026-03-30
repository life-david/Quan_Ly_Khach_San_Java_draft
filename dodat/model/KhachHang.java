package dodat.model;

public class KhachHang {
    public int id;
    public String name;
    public String sdt;
    public String email;
    public String quoctich;

    public KhachHang(int id, String name, String sdt, String email, String quoctich) {
        this.id = id;
        this.name = name;
        this.sdt = sdt;
        this.email = email;
        this.quoctich = quoctich;
    }
}