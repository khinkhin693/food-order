package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import databasesetup.DBConnection;
import entity.Cart;
import entity.CartView;

public class CartDAO {

    public void insert(Cart cart) {
        String sql = "INSERT INTO carts(user_id, product_id, price, qty, order_date) VALUES (?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, cart.getUser_id());
            ps.setLong(2, cart.getProduct_id());
            ps.setDouble(3, cart.getPrice());
            ps.setInt(4, cart.getQty());
            ps.setDate(5, cart.getOrderDate());

            ps.executeUpdate();
            System.out.println(">>> Cart inserted successfully");

        } catch (Exception e) {
            System.out.println(">>> CART INSERT ERROR");
            e.printStackTrace();
        }
    }
    
    
    public List<Cart> getByUserId(Long userId) {
        List<Cart> list = new ArrayList<>();
        String sql = "SELECT * FROM carts WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Cart(
                    rs.getLong("id"),
                    rs.getLong("user_id"),
                    rs.getLong("product_id"),
                    rs.getDouble("price"),
                    rs.getInt("qty"),
                    rs.getDate("order_date")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public void deleteByUserId(Long userId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement("DELETE FROM carts WHERE user_id=?")) {

            ps.setLong(1, userId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public List<CartView> getCartViewByUserId(Long userId) {

        List<CartView> list = new ArrayList<>();

        String sql =
            "SELECT c.id AS cart_id, c.qty, c.price, c.order_date, " +
            "p.id AS product_id, p.name AS product_name, p.image, " +
            "u.user_name " +
            "FROM carts c " +
            "JOIN products p ON c.product_id = p.id " +
            "JOIN users u ON c.user_id = u.id " +
            "WHERE c.user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CartView cv = new CartView();
                cv.setCartId(rs.getLong("cart_id"));
                cv.setProductId(rs.getLong("product_id"));
                cv.setProductName(rs.getString("product_name"));
                cv.setImage(rs.getBytes("image"));
                cv.setQty(rs.getInt("qty"));
                cv.setPrice(rs.getDouble("price"));
                cv.setSubTotal(rs.getInt("qty") * rs.getDouble("price"));
                cv.setUsername(rs.getString("user_name"));
                cv.setOrderDate(rs.getDate("order_date"));
                list.add(cv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }



}
