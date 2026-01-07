package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import databasesetup.DBConnection;
import entity.OrderDetail;

public class OrderDetailDAO {

    public void insert(OrderDetail od) {
        String sql = "INSERT INTO order_details " +
                     "(order_no, user_id, product_id, qty, price, unit_price, sub_total, order_date) " +
                     "VALUES (?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, od.getOrder_no());
            ps.setInt(2, od.getUser_id());
            ps.setInt(3, od.getProduct_id());
            ps.setInt(4, od.getQty());
            ps.setDouble(5, od.getPrice());
            ps.setDouble(6, od.getUnit_price());
            ps.setDouble(7, od.getSub_total());
            ps.setDate(8, od.getOrder_date());

            ps.executeUpdate();

            System.out.println(">>> ORDER DETAIL INSERT : productId=" + od.getProduct_id());

        } catch (Exception e) {
            System.out.println(">>> ORDER DETAIL INSERT ERROR");
            e.printStackTrace();
        }
    }

    // ===== Get Order Details with Product Name =====
    public List<OrderDetail> getDetailsByOrderNo(String orderNo) {
        List<OrderDetail> list = new ArrayList<>();
        
        // JOIN products table to get product name
        String sql = "SELECT od.*, p.name AS product_name " +
                     "FROM order_details od " +
                     "JOIN products p ON od.product_id = p.id " +
                     "WHERE od.order_no=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, orderNo);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                OrderDetail od = new OrderDetail(
                    rs.getString("order_no"),
                    rs.getInt("user_id"),
                    rs.getInt("product_id"),
                    rs.getInt("qty"),
                    rs.getDouble("price"),
                    rs.getDouble("unit_price"),
                    rs.getDouble("sub_total"),
                    rs.getDate("order_date")
                );
                od.setProductName(rs.getString("product_name")); // Product name set
                list.add(od);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
