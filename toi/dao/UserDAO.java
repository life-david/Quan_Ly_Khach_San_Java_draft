package toi.dao;

import dodat.dao.KhachHangDAO;
import dodat.model.KhachHang;
import java.sql.*;
import toi.database.DBConnection;
import toi.model.User;

public class UserDAO {

    // Đăng nhập: kiểm tra username và password
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("type"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone")
                );

                KhachHangDAO khachHangDAO = new KhachHangDAO();
                KhachHang customer = khachHangDAO.getByEmailOrPhone(user.getEmail(), user.getPhone());
                if (customer == null) {
                    customer = khachHangDAO.getByName(user.getFullName());
                }
                if (customer == null) {
                    customer = khachHangDAO.getByName(user.getUsername());
                }
                if (customer != null) {
                    user.setCustomerId(customer.id);
                }
                return user;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // đăng nhập thất bại
    }

    // Đăng ký: tạo user mới trong toi_db.users
    public User register(String username, String password, String fullName, String email, String phone) {
        String sql = "INSERT INTO users (username, password, type, full_name, email, phone) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, "customer"); // mặc định là khách hàng
            ps.setString(4, fullName);
            ps.setString(5, email);
            ps.setString(6, phone);
            
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                // Lấy ID vừa tạo
                ResultSet generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int userId = generatedKeys.getInt(1);
                    User user = new User(userId, username, password, "customer", fullName, email, phone);
                    System.out.println("Đăng ký user thành công!");
                    return user;
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi đăng ký user: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}