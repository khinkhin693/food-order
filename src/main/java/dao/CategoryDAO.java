package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import databasesetup.DBConnection;
import entity.Category;

public class CategoryDAO {
    private Connection connection;

    // Default constructor
    public CategoryDAO() {
        try {
            this.connection = DBConnection.getConnection(); // ✅ Initialize connection
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Create - Add category
    public boolean addCategory(Category category) throws SQLException {
        String sql = "INSERT INTO category(name, description) VALUES (?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, category.getName());
            stmt.setString(2, category.getDescription());
            return stmt.executeUpdate() > 0;
        }
    }

    // Read - Get all categories
    public List<Category> getAllCategories() throws SQLException {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM category";
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                list.add(new Category(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getString("description")
                ));
            }
        }
        return list;
    }

    // Read - Get single category by ID
    public Category getCategoryById(Long id) throws SQLException {
        String sql = "SELECT * FROM category WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Category(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getString("description")
                );
            }
        }
        return null;
    }

    // Update category
    public boolean updateCategory(Category category) throws SQLException {
        String sql = "UPDATE category SET name=?, description=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, category.getName());
            stmt.setString(2, category.getDescription());
            stmt.setLong(3, category.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    // Delete category
    public boolean deleteCategory(Long id) throws SQLException {
        String sql = "DELETE FROM category WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
    
    public int getCategoryCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM category";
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
