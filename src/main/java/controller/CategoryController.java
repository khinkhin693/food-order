package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import dao.CategoryDAO;
import entity.Category;
import databasesetup.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/category")
@MultipartConfig
public class CategoryController extends HttpServlet {

    private CategoryDAO categoryDAO;
    private Connection connection;

    @Override
    public void init() throws ServletException {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        categoryDAO = new CategoryDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action == null || action.equals("list")) {
            // page load / navbar click / after add → DB rows fetch
            try {
				listCategory(req, resp);
			} catch (SQLException | ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        } else {
            try {
                switch (action) {
                    case "new": // Add button click
                        req.setAttribute("category", null);
                        req.getRequestDispatcher("/layouts/categorys.jsp").forward(req, resp);
                        break;
                    case "edit":
                        showEditForm(req, resp);
                        break;
                    case "delete":
                        deleteCategory(req, resp);
                        break;
                    default:
                        listCategory(req, resp);
                        break;
                }
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String description = req.getParameter("description");

        try {
            if (id == null || id.isEmpty()) {
                categoryDAO.addCategory(new Category(name, description));
            } else {
                categoryDAO.updateCategory(new Category(Long.parseLong(id), name, description));
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        // POST → redirect to list to show updated DB rows
        resp.sendRedirect(req.getContextPath() + "/category?action=list");
    }

    private void listCategory(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        List<Category> list = categoryDAO.getAllCategories();
        req.setAttribute("categories", list);
        req.getRequestDispatcher("/layouts/categorys.jsp").forward(req, resp);
    }


    private void showEditForm(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {

        Long id = Long.parseLong(req.getParameter("id"));
        Category category = categoryDAO.getCategoryById(id);
        req.setAttribute("category", category);
        req.getRequestDispatcher("/layouts/categorys.jsp").forward(req, resp);
    }

    private void deleteCategory(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, IOException {

        Long id = Long.parseLong(req.getParameter("id"));
        categoryDAO.deleteCategory(id);
        resp.sendRedirect(req.getContextPath() + "/category?action=list");
    }
}
