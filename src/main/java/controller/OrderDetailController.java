package controller;

import java.io.IOException;

import dao.OrderDAO;
import dao.OrderDetailDAO;
import entity.Order;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/order-detail")
public class OrderDetailController extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAO();
    private OrderDetailDAO detailDAO = new OrderDetailDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String orderNo = req.getParameter("orderNo");

        Order order = orderDAO.getOrderByOrderNo(orderNo);
        var details = detailDAO.getDetailsByOrderNo(orderNo);

        req.setAttribute("order", order);
        req.setAttribute("details", details);

        req.getRequestDispatcher("/layouts/order-detail.jsp")
           .forward(req, resp);
    }
}
