package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import dao.PaymentDAO;
import databasesetup.DBConnection;
import entity.Payment;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/payment")
public class PaymentController extends HttpServlet {

    private PaymentDAO paymentDAO;
    private Connection connection;

    @Override
    public void init() throws ServletException {
        try {
            connection = DBConnection.getConnection();
            paymentDAO = new PaymentDAO();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null || action.equals("list")) {
            try {
				list(req, resp);
			} catch (SQLException | ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        } else if (action.equals("edit")) {
            try {
				edit(req, resp);
			} catch (SQLException | ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        } else if (action.equals("delete")) {
            try {
				delete(req, resp);
			} catch (SQLException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getParameter("id");
        String method = req.getParameter("method");
        String description = req.getParameter("description");

        try {
            if (id == null || id.isEmpty()) {
                paymentDAO.addPayment(new Payment(method, description));
            } else {
                paymentDAO.updatePayment(
                    new Payment(Long.parseLong(id), method, description)
                );
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        resp.sendRedirect("payment");
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {

        List<Payment> list = paymentDAO.getAllPayments();
        req.setAttribute("payments", list);
        req.getRequestDispatcher("/layouts/payments.jsp").forward(req, resp);
    }

    private void edit(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {

        Long id = Long.parseLong(req.getParameter("id"));
        Payment p = paymentDAO.getPaymentById(id);
        req.setAttribute("payment", p);
        list(req, resp);
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, IOException {

        Long id = Long.parseLong(req.getParameter("id"));
        paymentDAO.deletePayment(id);
        resp.sendRedirect("payment");
    }
}
