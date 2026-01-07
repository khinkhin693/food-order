//package dao;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import databasesetup.DBConnection;
//import entity.Liked;
//
//public class LikedDAO {
//    
//    public boolean isLiked(Long productId, Long userId) {
//        System.out.println("DAO: Checking if product " + productId + " is liked by user " + userId);
//        
//        String sql = "SELECT id FROM likes WHERE product_id=? AND user_id=?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//            
//            ps.setLong(1, productId);
//            ps.setLong(2, userId);
//            ResultSet rs = ps.executeQuery();
//            
//            boolean result = rs.next();
//            System.out.println("DAO: isLiked result = " + result);
//            return result;
//            
//        } catch (Exception e) {
//            System.out.println("DAO ERROR in isLiked: " + e.getMessage());
//            e.printStackTrace();
//        }
//        return false;
//    }
//    
//    public void insert(Liked liked) {
//        System.out.println("DAO: Inserting like for products " + liked.getProduct_id() + 
//                          ", user " + liked.getUser_id());
//        
//        String sql = "INSERT INTO likes(product_id, user_id) VALUES (?, ?)";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//            
//            ps.setLong(1, liked.getProduct_id());
//            ps.setLong(2, liked.getUser_id());
//            int rows = ps.executeUpdate();
//            
//            System.out.println("DAO: Inserted " + rows + " row(s)");
//            
//        } catch (Exception e) {
//            System.out.println("DAO ERROR in insert: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//    
//    public void delete(Long productId, Long userId) {
//        System.out.println("DAO: Deleting like for products " + productId + 
//                          ", user " + userId);
//        
//        String sql = "DELETE FROM likes WHERE product_id=? AND user_id=?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//            
//            ps.setLong(1, productId);
//            ps.setLong(2, userId);
//            int rows = ps.executeUpdate();
//            
//            System.out.println("DAO: Deleted " + rows + " row(s)");
//            
//        } catch (Exception e) {
//            System.out.println("DAO ERROR in delete: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//}
package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import databasesetup.DBConnection;
import entity.Liked;

public class LikedDAO {

    public boolean isLiked(Long productId, Long userId) {
        String sql = "SELECT id FROM likes WHERE product_id=? AND user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, productId);
            ps.setLong(2, userId);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void insert(Liked liked) {
        String sql = "INSERT INTO likes(product_id, user_id) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, liked.getProduct_id());
            ps.setLong(2, liked.getUser_id());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(Long productId, Long userId) {
        String sql = "DELETE FROM likes WHERE product_id=? AND user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, productId);
            ps.setLong(2, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<Long> getLikedProductIdsByUser(Long userId) {
        List<Long> productIds = new ArrayList<>();
        String sql = "SELECT product_id FROM likes WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                productIds.add(rs.getLong("product_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return productIds;
    }

}
