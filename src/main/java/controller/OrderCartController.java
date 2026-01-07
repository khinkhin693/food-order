package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.CartDAO;
import dao.PaymentDAO;
import dao.ProductDAO;
import entity.Cart;
import entity.CartView;
import entity.Payment;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

//@WebServlet("/order-cart")
//public class OrderCartController extends HttpServlet {
//
//    private CartDAO cartDAO = new CartDAO();
//    private ProductDAO productDAO = new ProductDAO();

//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        HttpSession session = req.getSession(false);
//        if (session == null) {
//            resp.sendRedirect("login.jsp");
//            return;
//        }
//
//        Long userId = (Long) session.getAttribute("user_id");
//
//        List<Cart> cartList = cartDAO.getByUserId(userId);
//
//        double total = 0;
//        for (Cart c : cartList) {
//            total += c.getPrice() * c.getQty();
//        }
//
//        req.setAttribute("cartList", cartList);
//        req.setAttribute("total", total);
//
//        req.getRequestDispatcher("/layouts/order_cart.jsp")
//           .forward(req, resp);
//    }
@WebServlet("/order-cart")
public class OrderCartController extends HttpServlet {

    private CartDAO cartDAO = new CartDAO();
    private PaymentDAO paymentDAO = new PaymentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user_id") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        Long userId = (Long) session.getAttribute("user_id");

        // ✅ 1. CartView List
        List<CartView> cartList = cartDAO.getCartViewByUserId(userId);

        // ✅ 2. Payment List
        List<Payment> paymentList;
        try {
            paymentList = paymentDAO.getAllPayments();
        } catch (SQLException e) {
            throw new ServletException("Cannot load payment methods", e);
        }

        // ✅ 3. Total
        double total = 0;
        for (CartView c : cartList) {
            total += c.getSubTotal();
        }

        // ✅ 4. Attributes
        req.setAttribute("cartList", cartList);
        req.setAttribute("total", total);
        req.setAttribute("paymentList", paymentList);

        if (!cartList.isEmpty()) {
            req.setAttribute("orderDate", cartList.get(0).getOrderDate());
            req.setAttribute("username", cartList.get(0).getUsername());
        }

        // ✅ 5. Forward
        req.getRequestDispatcher("/layouts/order_cart.jsp")
           .forward(req, resp);
    }
}



