package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import databasesetup.DBConnection;
import entity.Payment;

public class PaymentDAO {
	 private Connection connection;

	    // Default constructor
	    public PaymentDAO() {
	        try {
	            this.connection = DBConnection.getConnection(); // ✅ Initialize connection
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
    // ===== Add =====
    public void addPayment(Payment p) throws SQLException {
        String sql = "INSERT INTO payments(method, description) VALUES (?,?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, p.getMethod());
        ps.setString(2, p.getDescription());
        ps.executeUpdate();
    }

    // ===== List =====
    public List<Payment> getAllPayments() throws SQLException {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM payments";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(new Payment(
                rs.getLong("id"),
                rs.getString("method"),
                rs.getString("description")
            ));
        }
        return list;
    }

    // ===== Get By Id =====
    public Payment getPaymentById(Long id) throws SQLException {
        String sql = "SELECT * FROM payments WHERE id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setLong(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Payment(
                rs.getLong("id"),
                rs.getString("method"),
                rs.getString("description")
            );
        }
        return null;
    }

    // ===== Update =====
    public void updatePayment(Payment p) throws SQLException {
        String sql = "UPDATE payments SET method=?, description=? WHERE id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, p.getMethod());
        ps.setString(2, p.getDescription());
        ps.setLong(3, p.getId());
        ps.executeUpdate();
    }

    // ===== Delete =====
    public void deletePayment(Long id) throws SQLException {
        String sql = "DELETE FROM payments WHERE id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setLong(1, id);
        ps.executeUpdate();
    }
    
    public int getPaymentCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM payments";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }
}
