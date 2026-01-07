package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import databasesetup.DBConnection;
import entity.Order;

public class OrderDAO {

    // Insert new order
    public void insert(Order o) {
        String sql = "INSERT INTO orders(order_no, user_id, payment_id, final_total, order_date) VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, o.getOrder_no());
            ps.setInt(2, o.getUser_id());
            ps.setInt(3, o.getPayment_id());
            ps.setDouble(4, o.getFinal_total());
            ps.setDate(5, o.getOrder_date());
            ps.executeUpdate();

            System.out.println(">>> ORDER INSERT SUCCESS : " + o.getOrder_no());
        } catch (Exception e) {
            System.out.println(">>> ORDER INSERT ERROR");
            e.printStackTrace();
        }
    }

    // Get order by order_no
    public Order getOrderByOrderNo(String orderNo) {
        String sql = "SELECT * FROM orders WHERE order_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, orderNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Order(
                        rs.getString("order_no"),
                        rs.getInt("user_id"),
                        rs.getInt("payment_id"),
                        rs.getDouble("final_total"),
                        rs.getDate("order_date")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Revenue calculations
    public double getDailyRevenue() throws SQLException {
        String sql = "SELECT COALESCE(SUM(final_total),0) FROM orders WHERE DATE(order_date) = CURDATE()";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        }
        return 0;
    }

    public double getWeeklyRevenue() throws SQLException {
        String sql = "SELECT COALESCE(SUM(final_total),0) FROM orders WHERE YEARWEEK(order_date,1) = YEARWEEK(CURDATE(),1)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        }
        return 0;
    }

    public double getMonthlyRevenue() throws SQLException {
        String sql = "SELECT COALESCE(SUM(final_total),0) FROM orders WHERE MONTH(order_date)=MONTH(CURDATE()) AND YEAR(order_date)=YEAR(CURDATE())";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        }
        return 0;
    }

    // Get all orders with user name
    public List<Order> getAllOrdersWithUserName() throws SQLException {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT o.order_no, o.user_id, u.user_name, o.payment_id, o.final_total, o.order_date " +
                     "FROM orders o JOIN users u ON o.user_id = u.id ORDER BY o.order_date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Order o = new Order();
                o.setOrder_no(rs.getString("order_no"));
                o.setUser_id(rs.getInt("user_id"));
                o.setUser_name(rs.getString("user_name"));
                o.setPayment_id(rs.getInt("payment_id"));
                o.setFinal_total(rs.getDouble("final_total"));
                o.setOrder_date(rs.getDate("order_date"));
                orders.add(o);
            }
        }
        return orders;
    }
}
