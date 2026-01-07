package controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import dao.CartDAO;
import dao.OrderDAO;
import dao.OrderDetailDAO;
import dao.StockDAO;
import entity.Cart;
import entity.Order;
import entity.OrderDetail;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/order-submit")
public class OrderSubmitController extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAO();
    private OrderDetailDAO detailDAO = new OrderDetailDAO();
    private CartDAO cartDAO = new CartDAO();
    private StockDAO stockDAO = new StockDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        HttpSession session = req.getSession();
        Long userId = (Long) session.getAttribute("user_id");
        int paymentId = Integer.parseInt(req.getParameter("payment_id"));

        List<Cart> carts = cartDAO.getByUserId(userId);

        String orderNo = "ORD-" + System.currentTimeMillis();
        double finalTotal = 0;

        for (Cart c : carts) {
            finalTotal += c.getPrice() * c.getQty();
        }

        // 1️⃣ Insert Order
        orderDAO.insert(new Order(
            orderNo,
            userId.intValue(),
            paymentId,
            finalTotal,
            new Date(System.currentTimeMillis())
        ));

        // 2️⃣ Insert OrderDetails & Reduce Stock
        for (Cart c : carts) {
            double sub = c.getPrice() * c.getQty();

            detailDAO.insert(new OrderDetail(
                orderNo,
                userId.intValue(),
                c.getProduct_id().intValue(),
                c.getQty(),
                c.getPrice(),
                c.getPrice(),
                sub,
                new Date(System.currentTimeMillis())
            ));

            try {
                stockDAO.reduceStockFIFO(c.getProduct_id(), c.getQty());
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        // 3️⃣ Clear Cart
        cartDAO.deleteByUserId(userId);

        // 4️⃣ Forward to voucher.jsp with orderNo
        req.setAttribute("orderNo", orderNo);
        req.getRequestDispatcher("/layouts/voucher.jsp")
           .forward(req, resp);
    }
}


