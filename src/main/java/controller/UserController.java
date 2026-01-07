package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import dao.UserDAO;
import databasesetup.DBConnection;
import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utility.PasswordUtil;

@WebServlet("/user")
public class UserController extends HttpServlet {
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
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Get form parameters
        String userName = req.getParameter("userName");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        // Hash password (optional)
        String hashedPassword = PasswordUtil.hashPassword(password);
        // Create user object
        User newUser = new User(userName, email, hashedPassword);
        boolean isAdded = userDAO.addUser(newUser);
        if (isAdded) {
            // Success → redirect
            resp.sendRedirect(req.getContextPath() + "/layouts/Mandalay-group.jsp");
        } else {
            // Failure → show error
            req.setAttribute("errorMessage", "Registration failed. Try again.");
            req.getRequestDispatcher("/layouts/createUser.jsp").forward(req, resp);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }
}



