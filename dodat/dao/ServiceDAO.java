package dodat.dao;

import dodat.database.DBConnection;
import dodat.model.Service;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {

    public Service getServiceById(int id) {
        String query = "SELECT * FROM services WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Service(
                            rs.getInt("id"),
                            rs.getString("tenDichVu"),
                            rs.getString("loai"),
                            rs.getDouble("gia"),
                            rs.getString("donvi"),
                            rs.getInt("soluong")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateServiceQuantity(int id, int newQuantity) {
        String query = "UPDATE services SET soluong = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, newQuantity);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Service> getAllServices() {
        List<Service> services = new ArrayList<>();
        String query = "SELECT * FROM services";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Service service = new Service(
                        rs.getInt("id"),
                        rs.getString("tenDichVu"),
                        rs.getString("loai"),
                        rs.getDouble("gia"),
                        rs.getString("donvi"),
                        rs.getInt("soluong")
                );
                services.add(service);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return services;
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public boolean addService(Service service) {
        String query = "INSERT INTO services (tenDichVu, loai, gia, donvi, soluong) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, service.getTenDichVu());
            pstmt.setString(2, service.getLoai());
            pstmt.setDouble(3, service.getGia());
            pstmt.setString(4, service.getDonVi());
            pstmt.setInt(5, service.getSoLuong());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateService(Service service) {
        String query = "UPDATE services SET tenDichVu = ?, loai = ?, gia = ?, donvi = ?, soluong = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, service.getTenDichVu());
            pstmt.setString(2, service.getLoai());
            pstmt.setDouble(3, service.getGia());
            pstmt.setString(4, service.getDonVi());
            pstmt.setInt(5, service.getSoLuong());
            pstmt.setInt(6, service.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteService(int id) {
        String query = "DELETE FROM services WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}