package dodat.model;

public class BookService {
    private int id;
    private int customerId;
    private int serviceId;
    private String name;
    private int quantity;
    private String time;
    private double thanhTien;

    public BookService(int id, int customerId, int serviceId, String name, int quantity, String time, double thanhTien) {
        this.id = id;
        this.customerId = customerId;
        this.serviceId = serviceId;
        this.name = name;
        this.quantity = quantity;
        this.time = time;
        this.thanhTien = thanhTien;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(double thanhTien) {
        this.thanhTien = thanhTien;
    }
}