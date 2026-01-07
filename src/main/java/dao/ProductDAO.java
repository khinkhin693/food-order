package dao;

import java.sql.*;
import java.util.*;

import databasesetup.DBConnection;
import entity.Product;

public class ProductDAO {
    private Connection con;

    // Default constructor
    public ProductDAO() {
        try {
            this.con = DBConnection.getConnection(); // ✅ Initialize connection
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addProduct(Product p) throws SQLException {
        String sql = "INSERT INTO products(name, barcode, category_id, image) VALUES(?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setString(2, p.getBarcode());
        ps.setLong(3, p.getCategoryId());
        ps.setBytes(4, p.getImage());
        ps.executeUpdate();
    }

    public void updateProduct(Product p) throws SQLException {
        String sql = "UPDATE products SET name=?, barcode=?, category_id=?, image=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setString(2, p.getBarcode());
        ps.setLong(3, p.getCategoryId());
        ps.setBytes(4, p.getImage());
        ps.setLong(5, p.getId());
        ps.executeUpdate();
    }

    public void deleteProduct(Long id) throws SQLException {
        PreparedStatement ps =
            con.prepareStatement("DELETE FROM products WHERE id=?");
        ps.setLong(1, id);
        ps.executeUpdate();
    }
    
    public Product getProductById(Long id) throws SQLException {
        String sql = "SELECT p.*, c.name AS category_name, s.remain_qty, s.price " +
                     "FROM products p " +
                     "LEFT JOIN category c ON p.category_id = c.id " +
                     "LEFT JOIN stocks s ON p.id = s.product_id " +
                     "WHERE p.id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setLong(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Product p = new Product(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("barcode"),
                rs.getLong("category_id"),
                rs.getBytes("image")
            );
            p.setCategoryName(rs.getString("category_name"));
            p.setRemainQty(rs.getLong("remain_qty"));  // Stock remaining qty
            p.setPrice(rs.getDouble("price"));         // Stock price
            return p;
        }
        return null;
    }
    
    public List<Product> getAllProducts() throws SQLException {
        List<Product> list = new ArrayList<>();

        String sql = "SELECT p.*, c.name AS category_name " +
                     "FROM products p " +
                     "LEFT JOIN category c ON p.category_id = c.id";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Product p = new Product(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("barcode"),
                rs.getLong("category_id"),
                rs.getBytes("image")
            );
            p.setCategoryName(rs.getString("category_name"));
            list.add(p);
        }
        return list;
    }
    
    public int getProductCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM products"; // table name မှန်အောင် 확인

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return count;
    }

    public List<Product> getProductsByCategoryId(Long categoryId) throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT p.*, c.name AS category_name " +
                     "FROM products p " +
                     "LEFT JOIN category c ON p.category_id = c.id " +
                     "WHERE p.category_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, categoryId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Product p = new Product(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getString("barcode"),
                    rs.getLong("category_id"),
                    rs.getBytes("image")
                );
                p.setCategoryName(rs.getString("category_name"));
                list.add(p);
            }
        }
        return list;
    }

    
    public List<Product> getProductsByCategory(Long categoryId) throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE category_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, categoryId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getString("barcode"),
                    rs.getLong("category_id"),
                    rs.getBytes("image")
                );
                list.add(p);
            }
        }
        return list;
    }
    public List<Product> getProductsByIds(List<Long> ids) throws SQLException {
        List<Product> list = new ArrayList<>();
        if (ids == null || ids.isEmpty()) return list;

        // SQL IN clause ပြင်ဆင်
        StringBuilder sb = new StringBuilder("SELECT * FROM products WHERE id IN (");
        for (int i = 0; i < ids.size(); i++) {
            sb.append("?");
            if (i < ids.size() - 1) sb.append(",");
        }
        sb.append(")");

        try (PreparedStatement ps = con.prepareStatement(sb.toString())) {
            for (int i = 0; i < ids.size(); i++) {
                ps.setLong(i + 1, ids.get(i));
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Product p = new Product(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getString("barcode"),
                    rs.getLong("category_id"),
                    rs.getBytes("image")
                );
                list.add(p);
            }
        }

        return list;
    }
    

    public List<Product> getTopSellingProducts() throws SQLException {

        List<Product> list = new ArrayList<>();

        String sql =
            "SELECT p.id, p.name, SUM(od.qty) AS soldQty " +
            "FROM order_details od " +
            "JOIN products p ON od.product_id = p.id " +
            "GROUP BY p.id, p.name " +
            "ORDER BY soldQty DESC " +
            "LIMIT 5";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Product p = new Product();
            p.setId(rs.getLong("id"));
            p.setName(rs.getString("name"));
            p.setSoldQty(rs.getInt("soldQty"));
            list.add(p);
        }

        return list;
    }




    
    
    
}
