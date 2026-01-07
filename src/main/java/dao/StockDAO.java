package dao;

import java.sql.*;
import java.util.*;

import databasesetup.DBConnection;
import entity.Stock;

public class StockDAO {
    private Connection connection;

    // Default constructor
    public StockDAO() {
        try {
            this.connection = DBConnection.getConnection(); // ✅ Initialize connection
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addStock(Stock s) throws SQLException {
        // Stock table ထဲ insert
        String sql = "INSERT INTO stocks(product_id, insert_qty, remain_qty, price, cost, insert_date, expiry_date) VALUES(?,?,?,?,?,?,?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setLong(1, s.getProductId());
        ps.setLong(2, s.getInsertQty());
        ps.setLong(3, s.getRemainQty());
        ps.setDouble(4, s.getPrice());
        ps.setDouble(5, s.getCost());
        ps.setDate(6, s.getInsertDate());
        ps.setDate(7, s.getExpiryDate());
        ps.executeUpdate();
    }

    public long getTotalRemainQty(Long productId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(remain_qty),0) FROM stocks WHERE product_id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setLong(1, productId);

        ResultSet rs = ps.executeQuery();
        if(rs.next()){
            return rs.getLong(1);
        }
        return 0;
    }

    // Update Stock
    public void updateStock(Stock s) throws SQLException {
        String sql = "UPDATE stocks SET product_id=?, insert_qty=?, remain_qty=?, price=?, cost=?, insert_date=?, expiry_date=? WHERE id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setLong(1, s.getProductId());
        ps.setLong(2, s.getInsertQty());
        ps.setLong(3, s.getRemainQty());
        ps.setDouble(4, s.getPrice());
        ps.setDouble(5, s.getCost());
        ps.setDate(6, s.getInsertDate());
        ps.setDate(7, s.getExpiryDate());
        ps.setLong(8, s.getId());
        ps.executeUpdate();
    }

    // Delete Stock
    public void deleteStock(Long id) throws SQLException {
        PreparedStatement ps = connection.prepareStatement("DELETE FROM stocks WHERE id=?");
        ps.setLong(1, id);
        ps.executeUpdate();
    }

    // Get Stock by ID
    public Stock getStockById(Long id) throws SQLException {
        String sql = "SELECT * FROM stocks WHERE id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setLong(1, id);
        ResultSet rs = ps.executeQuery();
        if(rs.next()) {
            return new Stock(
                rs.getLong("id"),
                rs.getLong("product_id"),
                rs.getLong("insert_qty"),
                rs.getLong("remain_qty"),
                rs.getDouble("price"),
                rs.getDouble("cost"),
                rs.getDate("insert_date"),
                rs.getDate("expiry_date")
            );
        }
        return null;
    }

    // Get all stocks
    public List<Stock> getAllStocks() throws SQLException {
        List<Stock> list = new ArrayList<>();
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM stocks ORDER BY insert_date ASC"); // FIFO အရ sort
        while(rs.next()) {
            list.add(new Stock(
                rs.getLong("id"),
                rs.getLong("product_id"),
                rs.getLong("insert_qty"),
                rs.getLong("remain_qty"),
                rs.getDouble("price"),
                rs.getDouble("cost"),
                rs.getDate("insert_date"),
                rs.getDate("expiry_date")
            ));
        }
        return list;
    }

    public double getLatestPrice(Long productId) throws SQLException {
        String sql = "SELECT price FROM stocks WHERE product_id=? ORDER BY insert_date DESC LIMIT 1";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setLong(1, productId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) return rs.getDouble("price");
        return 0;
    }
    
    public void reduceStockFIFO(Long productId, int qty) throws SQLException {

        String sql = "SELECT * FROM stocks WHERE product_id=? AND remain_qty>0 ORDER BY insert_date ASC";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setLong(1, productId);
        ResultSet rs = ps.executeQuery();

        int remaining = qty;

        while (rs.next() && remaining > 0) {
            long stockId = rs.getLong("id");
            long stockRemain = rs.getLong("remain_qty");

            if (stockRemain >= remaining) {
                updateRemain(stockId, stockRemain - remaining);
                remaining = 0;
            } else {
                updateRemain(stockId, 0);
                remaining -= stockRemain;
            }
        }
    }

    private void updateRemain(long stockId, long newQty) throws SQLException {
        PreparedStatement ps =
            connection.prepareStatement("UPDATE stocks SET remain_qty=? WHERE id=?");
        ps.setLong(1, newQty);
        ps.setLong(2, stockId);
        ps.executeUpdate();
    }


    public List<Stock> getNearlyExpiryFIFOStocks() throws SQLException {

        List<Stock> list = new ArrayList<>();

        String sql = """
            SELECT s.id, s.product_id, p.name AS product_name,
                   s.remain_qty, s.insert_date, s.expiry_date
            FROM stocks s
            JOIN products p ON s.product_id = p.id
            WHERE s.remain_qty > 0
              AND s.expiry_date BETWEEN CURDATE()
              AND DATE_ADD(CURDATE(), INTERVAL 7 DAY)
            ORDER BY s.insert_date ASC
        """;

        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Stock s = new Stock();
            s.setId(rs.getLong("id"));
            s.setProductId(rs.getLong("product_id"));
            s.setProductName(rs.getString("product_name")); // ✅ fill productName
            s.setRemainQty(rs.getLong("remain_qty"));
            s.setInsertDate(rs.getDate("insert_date"));
            s.setExpiryDate(rs.getDate("expiry_date"));

            list.add(s);
        }

        return list;
    }
    
    public List<Stock> getLowQuantityStocks(int limitQty) throws SQLException {

        List<Stock> list = new ArrayList<>();

        String sql = """
            SELECT s.product_id,
                   p.name AS product_name,
                   SUM(s.remain_qty) AS total_qty
            FROM stocks s
            JOIN products p ON s.product_id = p.id
            GROUP BY s.product_id, p.name
            HAVING total_qty <= ?
            ORDER BY total_qty ASC
        """;

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, limitQty);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Stock s = new Stock();
            s.setProductId(rs.getLong("product_id"));
            s.setProductName(rs.getString("product_name"));
            s.setRemainQty(rs.getLong("total_qty"));
            list.add(s);
        }

        return list;
    }


}
