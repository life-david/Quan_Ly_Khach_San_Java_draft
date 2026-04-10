package dodat.dao;

import dodat.database.DBConnection;
import dodat.model.BookService;
import dodat.model.Service;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookServiceDAO {
    public boolean addBooking(int customerId, int serviceId, int quantity) {
        if (quantity <= 0) {
            return false;
        }

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            Service service = getServiceById(conn, serviceId);
            if (service == null || service.getSoLuong() < quantity) {
                if (conn != null) {
                    conn.rollback();
                }
                return false;
            }

            String customerName = getCustomerNameById(conn, customerId);
            if (customerName == null || customerName.trim().isEmpty()) {
                if (conn != null) {
                    conn.rollback();
                }
                return false;
            }

            double thanhTien = quantity * service.getGia();
            String insertSql = "INSERT INTO bookservices (customer_id, service_id, name, quantity, thanh_tien) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setInt(1, customerId);
                ps.setInt(2, serviceId);
                ps.setString(3, customerName);
                ps.setInt(4, quantity);
                ps.setDouble(5, thanhTien);
                if (ps.executeUpdate() <= 0) {
                    conn.rollback();
                    return false;
                }
            }

            int newQuantity = service.getSoLuong() - quantity;
            if (!updateServiceQuantity(conn, serviceId, newQuantity)) {
                conn.rollback();
                return false;
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public List<BookService> getAllBookings() {
        List<BookService> list = new ArrayList<>();
        String sql = "SELECT * FROM bookservices ORDER BY time DESC, id DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new BookService(
                        rs.getInt("id"),
                        rs.getInt("customer_id"),
                        rs.getInt("service_id"),
                    rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getString("time"),
                        rs.getDouble("thanh_tien")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<BookService> getBookingsByCustomerId(int customerId) {
        List<BookService> list = new ArrayList<>();
        String sql = "SELECT * FROM bookservices WHERE customer_id = ? ORDER BY time DESC, id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new BookService(
                            rs.getInt("id"),
                            rs.getInt("customer_id"),
                            rs.getInt("service_id"),
                            rs.getString("name"),
                            rs.getInt("quantity"),
                            rs.getString("time"),
                            rs.getDouble("thanh_tien")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean deleteBooking(int bookingId, int customerId) {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            int serviceId = -1;
            int quantity = 0;

            String findSql = "SELECT service_id, quantity FROM bookservices WHERE id = ? AND customer_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(findSql)) {
                ps.setInt(1, bookingId);
                ps.setInt(2, customerId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }
                    serviceId = rs.getInt("service_id");
                    quantity = rs.getInt("quantity");
                }
            }

            String deleteSql = "DELETE FROM bookservices WHERE id = ? AND customer_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteSql)) {
                ps.setInt(1, bookingId);
                ps.setInt(2, customerId);
                if (ps.executeUpdate() <= 0) {
                    conn.rollback();
                    return false;
                }
            }

            Service service = getServiceById(conn, serviceId);
            if (service == null) {
                conn.rollback();
                return false;
            }

            if (!updateServiceQuantity(conn, serviceId, service.getSoLuong() + quantity)) {
                conn.rollback();
                return false;
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private Service getServiceById(Connection conn, int id) throws SQLException {
        String query = "SELECT * FROM services WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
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
        }
        return null;
    }

    private boolean updateServiceQuantity(Connection conn, int id, int newQuantity) throws SQLException {
        String query = "UPDATE services SET soluong = ? WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, newQuantity);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        }
    }

    private String getCustomerNameById(Connection conn, int customerId) throws SQLException {
        String query = "SELECT name FROM bangkhachhang WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, customerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("name");
                }
            }
        }
        return null;
    }
}