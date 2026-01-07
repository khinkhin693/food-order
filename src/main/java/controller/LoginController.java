package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import dao.UserDAO;
import databasesetup.DBConnection;
import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import utility.PasswordUtil;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;
    private Connection connection;

    @Override
    public void init() throws ServletException {
        try {
            connection = DBConnection.getConnection();
            userDAO = new UserDAO();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String mode = req.getParameter("mode");
        if (!"checkLogin".equals(mode)) return;

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        User user = userDAO.getUserByEmail(email);

        if (user != null && PasswordUtil.checkPassword(password, user.getPassword())) {

            HttpSession session = req.getSession();
            session.setAttribute("user_id", user.getId());      // ✅ Needed for like
            session.setAttribute("loginUser", user);           // Optional

            if ("ADMIN".equals(user.getRole().name())) {
                resp.sendRedirect(req.getContextPath() + "/layouts/Mandalay-group.jsp");
            } else {
                resp.sendRedirect(req.getContextPath() + "/layouts/User-group.jsp");
            }

        } else {
            req.setAttribute("errorMessage", "Invalid username or password");
            req.getRequestDispatcher("/layouts/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }
}
