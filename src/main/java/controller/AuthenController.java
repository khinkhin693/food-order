package controller;

import java.io.*;
import java.util.List;
import java.sql.Connection;

import dao.AuthenDAO;
import databasesetup.DBConnection;
import entity.Authen;
import entity.Role;

import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/authen")
@MultipartConfig(maxFileSize = 1024*1024*5)
public class AuthenController extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            AuthenDAO authenDAO = new AuthenDAO(DBConnection.getConnection());
            String action = req.getParameter("action");

            if (action == null || action.equals("list")) {
                req.setAttribute("authens", authenDAO.getAllAuthens());
            } 
            else if ("edit".equals(action)) {
                Long id = Long.parseLong(req.getParameter("id"));
                req.setAttribute("authen", authenDAO.getAuthenById(id));
                req.setAttribute("authens", authenDAO.getAllAuthens());
            } 
            else if ("delete".equals(action)) {
                authenDAO.deleteAuthen(Long.parseLong(req.getParameter("id")));
                resp.sendRedirect("authen?action=list");
                return;
            }

            req.getRequestDispatcher("/layouts/authen.jsp").forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            AuthenDAO authenDAO = new AuthenDAO(DBConnection.getConnection());

            String id = req.getParameter("id");
            String userName = req.getParameter("userName");
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            Role role = Role.valueOf(req.getParameter("role"));

            Authen a = new Authen(userName, email, password);
            a.setRole(role);

            if (id == null || id.isEmpty()) {
                authenDAO.addAuthen(a);
            } else {
                a.setId(Long.parseLong(id));
                authenDAO.updateAuthen(a);
            }

            resp.sendRedirect("authen?action=list");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
