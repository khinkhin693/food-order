package dao;

import java.sql.*;
import java.util.*;
import entity.Authen;
import entity.Role;

public class AuthenDAO {

    private Connection con;

    public AuthenDAO(Connection con) {
        this.con = con;
    }

    // CREATE
    public void addAuthen(Authen a) throws SQLException {
        String sql = "INSERT INTO users(user_name, email, password, role) VALUES(?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, a.getUserName());
        ps.setString(2, a.getEmail());
        ps.setString(3, a.getPassword());
        ps.setString(4, a.getRole().name());
        ps.executeUpdate();
    }

    // UPDATE
    public void updateAuthen(Authen a) throws SQLException {
        String sql = "UPDATE users SET user_name=?, email=?, password=?, role=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, a.getUserName());
        ps.setString(2, a.getEmail());
        ps.setString(3, a.getPassword());
        ps.setString(4, a.getRole().name());
        ps.setLong(5, a.getId());
        ps.executeUpdate();
    }

    // DELETE
    public void deleteAuthen(Long id) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM users WHERE id=?"
        );
        ps.setLong(1, id);
        ps.executeUpdate();
    }

    // GET BY ID
    public Authen getAuthenById(Long id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setLong(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Authen(
                rs.getLong("id"),
                rs.getString("user_name"),
                rs.getString("email"),
                rs.getString("password"),
                Role.valueOf(rs.getString("role"))
            );
        }
        return null;
    }

    // GET ALL
    public List<Authen> getAllAuthens() throws SQLException {
        List<Authen> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM users ORDER BY id DESC");

        while (rs.next()) {
            list.add(new Authen(
                rs.getLong("id"),
                rs.getString("user_name"),
                rs.getString("email"),
                rs.getString("password"),
                Role.valueOf(rs.getString("role"))
            ));
        }
        return list;
    }
}
