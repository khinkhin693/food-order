package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import databasesetup.DBConnection;
import entity.User;

public class UserDAO {

    private Connection connection;

    // Default constructor
    public UserDAO() {
        try {
            this.connection = DBConnection.getConnection(); // ✅ Initialize connection
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ========= Add user ===========
    public boolean addUser(User user) {
        String sql = "INSERT INTO users (user_name, email, password, role) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, user.getUserName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPassword());
            stmt.setString(4, user.getRole().name());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    //========= checkLogin ===========
    public User getUserByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            var rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setUserName(rs.getString("user_name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(entity.Role.valueOf(rs.getString("role")));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

 // User row count
    public int getUserCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM users"; // table name မှန်အောင် 확인

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return count;
    }
    public User getUserById(long id) {
        User user = null;
        String sql = "SELECT * FROM users WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setId(rs.getLong("id"));
                user.setName(rs.getString("name")); // Name column
                // သင်လိုအပ်သလို email, phone စတာတွေ add လုပ်နိုင်
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
}
