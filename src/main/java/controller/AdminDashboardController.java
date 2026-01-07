package controller;

import dao.CategoryDAO;
import dao.ProductDAO;
import dao.UserDAO;
import dao.PaymentDAO;
import dao.StockDAO;
import dao.OrderDAO;
import dao.OrderDetailDAO;
import entity.Order;
import entity.OrderDetail;
import entity.Product;
import entity.Stock;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/dashboard")
public class AdminDashboardController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ===== DAO Instances =====
        CategoryDAO categoryDAO = new CategoryDAO();
        ProductDAO productDAO = new ProductDAO();
        UserDAO userDAO = new UserDAO();
        PaymentDAO paymentDAO = new PaymentDAO();
        StockDAO stockDAO = new StockDAO();
        OrderDAO orderDAO = new OrderDAO();

        // ===== Counts =====
        int categoryCount = categoryDAO.getCategoryCount();
        int productCount  = productDAO.getProductCount();
        int userCount     = userDAO.getUserCount();
        int paymentCount  = paymentDAO.getPaymentCount();

        // ===== Top Selling Products =====
        List<Product> topProducts = new ArrayList<>();
        try {
            topProducts = productDAO.getTopSellingProducts();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        
        List<Order> orders = new ArrayList<>();
        try {
            orders = orderDAO.getAllOrdersWithUserName();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("orders", orders);

        // ===== Nearly Expiry FIFO Stocks (7 days) =====
        List<Stock> nearlyExpiryStocks = new ArrayList<>();
        try {
            nearlyExpiryStocks = stockDAO.getNearlyExpiryFIFOStocks();
        } catch (SQLException e) {
            e.printStackTrace();
        }

     // ===== Low Quantity Stocks (<=10) =====
        List<Stock> lowStocks = new ArrayList<>();
        try {
            lowStocks = stockDAO.getLowQuantityStocks(10);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("lowStocks", lowStocks);
     // DashboardController ထဲ
        OrderDetailDAO orderDetailDAO = new OrderDetailDAO();

        // Orders တွေ list ထဲမှာ OrderDetails တွေ ထည့်
        for (Order o : orders) {
            List<OrderDetail> details = orderDetailDAO.getDetailsByOrderNo(o.getOrder_no());
            o.setOrderDetails(details); // Order entity မှာ List<OrderDetail> orderDetails field ထည့်ထားရမယ်
        }


        // ===== Revenue =====
        double dailyRevenue = 0;
        double weeklyRevenue = 0;
        double monthlyRevenue = 0;
        try {
            dailyRevenue   = orderDAO.getDailyRevenue();
            weeklyRevenue  = orderDAO.getWeeklyRevenue();
            monthlyRevenue = orderDAO.getMonthlyRevenue();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // ===== Set Attributes =====
        request.setAttribute("categoryCount", categoryCount);
        request.setAttribute("productCount", productCount);
        request.setAttribute("userCount", userCount);
        request.setAttribute("paymentCount", paymentCount);

        request.setAttribute("topProducts", topProducts);
        request.setAttribute("nearlyExpiryStocks", nearlyExpiryStocks);

        request.setAttribute("dailyRevenue", dailyRevenue);
        request.setAttribute("weeklyRevenue", weeklyRevenue);
        request.setAttribute("monthlyRevenue", monthlyRevenue);

        // ===== Forward to JSP =====
        request.getRequestDispatcher("/layouts/dashboard.jsp")
               .forward(request, response);
    }
}
