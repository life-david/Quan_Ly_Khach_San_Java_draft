package dodat.dao;

import dodat.database.DBConnection;
import dodat.model.KhachHang;
import java.sql.*;
import java.util.*;

public class KhachHangDAO {

    public KhachHang getById(int id) {
        String sql = "SELECT * FROM bangkhachhang WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new KhachHang(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("sdt"),
                            rs.getString("email"),
                            rs.getString("quoctich")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public KhachHang getByEmailOrPhone(String email, String phone) {
        String sql = "SELECT * FROM bangkhachhang WHERE email = ? OR sdt = ? LIMIT 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, phone);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new KhachHang(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("sdt"),
                            rs.getString("email"),
                            rs.getString("quoctich")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public KhachHang getByName(String name) {
        String sql = "SELECT * FROM bangkhachhang WHERE name = ? LIMIT 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new KhachHang(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("sdt"),
                            rs.getString("email"),
                            rs.getString("quoctich")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // CREATE - Với auto-increment ID (dùng cho đăng ký tự động)
    public KhachHang addKhachHangWithAutoId(String name, String sdt, String email, String quoctich) {
        String sql = "INSERT INTO bangkhachhang (name, sdt, email, quoctich) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            conn.setAutoCommit(true);

            ps.setString(1, name);
            ps.setString(2, sdt);
            ps.setString(3, email);
            ps.setString(4, quoctich);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                ResultSet generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    System.out.println("====================");
                    System.out.println("| Thêm thành công! |");
                    System.out.println("====================");
                    return new KhachHang(id, name, sdt, email, quoctich);
                }
            } else {
                System.out.println("====================");
                System.out.println("| Thêm thất bại!   |");
                System.out.println("====================");
            }

        } catch (Exception e) {
            System.out.println("Lỗi khi thêm khách hàng: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // CREATE
    public void addKhachHang(KhachHang kh) {
        String sql = "INSERT INTO bangkhachhang(id, name, sdt, email, quoctich) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            conn.setAutoCommit(true);  // Ensure auto-commit is enabled

            ps.setInt(1, kh.id);
            ps.setString(2, kh.name);
            ps.setString(3, kh.sdt);
            ps.setString(4, kh.email);
            ps.setString(5, kh.quoctich);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("====================");
                System.out.println("| Thêm thành công! |");
                System.out.println("====================");
            } else {
                System.out.println("====================");
                System.out.println("| Thêm thất bại!   |");
                System.out.println("====================");
            }

        } catch (Exception e) {
            System.out.println("Lỗi khi thêm khách hàng: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // READ
    public List<KhachHang> getAll() {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT * FROM bangkhachhang";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new KhachHang(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("sdt"),
                        rs.getString("email"),
                        rs.getString("quoctich")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // UPDATE
    public void updateKhachHang(KhachHang kh) {
        String sql = "UPDATE bangkhachhang SET name=?, sdt=?, email=?, quoctich=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kh.name);
            ps.setString(2, kh.sdt);
            ps.setString(3, kh.email);
            ps.setString(4, kh.quoctich);
            ps.setInt(5, kh.id);

            ps.executeUpdate();
            System.out.println("Update thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteKhachHang(int id) {
        String sql = "DELETE FROM bangkhachhang WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Xóa thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}