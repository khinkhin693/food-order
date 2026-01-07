package controller;

import java.io.*;
import java.sql.Connection;
import java.util.List;

import dao.CategoryDAO;
import dao.ProductDAO;
import dao.StockDAO;
import databasesetup.DBConnection;
import entity.Product;

import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/card")
public class UserPageController extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Connection con = DBConnection.getConnection();
            ProductDAO productDAO = new ProductDAO();
            CategoryDAO categoryDAO = new CategoryDAO();
            StockDAO stockDao = new StockDAO();

            // categories for filter (optional)
            req.setAttribute("categories", categoryDAO.getAllCategories());

            // get all products
            List<Product> products = productDAO.getAllProducts();
            for (Product p : products) {
                p.setTotalQty(stockDao.getTotalRemainQty(p.getId()));
                p.setPrice(stockDao.getLatestPrice(p.getId()));
            }
            req.setAttribute("products", products);

            // forward to card JSP
            req.getRequestDispatcher("/layouts/card-show.jsp").forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
